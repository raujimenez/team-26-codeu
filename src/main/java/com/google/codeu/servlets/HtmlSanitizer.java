package com.google.codeu.servlets;

import com.google.codeu.data.Listing;
import com.google.codeu.data.Message;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;

/**
 * Shared HTML sanitizing for user-supplied post text. Used both when text is stored and when it is
 * returned to the browser (so content already in the Datastore is cleaned on output as well).
 */
final class HtmlSanitizer {

  private HtmlSanitizer() {}

  /** Allow-list for post bodies: Jsoup "relaxed" (img src limited to http/https) plus span and s. */
  private static Whitelist richTextWhitelist() {
    Whitelist whitelist = Whitelist.relaxed();
    whitelist.addTags("span");
    whitelist.addTags("s");
    return whitelist;
  }

  /** Sanitizes rich post text. Returns null for null input. */
  static String cleanRichText(String html) {
    if (html == null) {
      return null;
    }
    return Jsoup.clean(html, richTextWhitelist());
  }

  /** Turns bare image URLs into img tags, then sanitizes the whole result. */
  static String cleanRichTextWithImages(String userText) {
    if (userText == null) {
      return "";
    }
    String regex = "(?<![=\"'])(https?://[^\\s\"'<>]+\\.(png|jpg|gif))";
    String replacement = "<img src=\"$1\" />";
    return cleanRichText(userText.replaceAll(regex, replacement));
  }

  /** Sanitizes the text of every message. */
  static List<Message> cleanMessages(List<Message> messages) {
    List<Message> cleaned = new ArrayList<>();
    for (Message m : messages) {
      cleaned.add(new Message(m.getId(), m.getUser(), cleanRichText(m.getText()), m.getTimestamp()));
    }
    return cleaned;
  }

  /** Sanitizes the text of every listing. */
  static List<Listing> cleanListings(List<Listing> listings) {
    List<Listing> cleaned = new ArrayList<>();
    for (Listing l : listings) {
      cleaned.add(new Listing(l.getId(), l.getUser(), l.getTitle(), cleanRichText(l.getText()),
          l.getTimestamp(), l.getLat(), l.getLng(), l.getContent(), l.getPrice(), l.getImageUrl()));
    }
    return cleaned;
  }
}
