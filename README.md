## Overview
This project was built out of the need to help college students safely and securely buy and sell items while in school. This is a fork of our original project (Big thanks to the CodeU team for the hardwork we put in!) that will be rewritten in React.

## Getting Started
Work in progress


## Deployment note: App Engine Java 8 runtime is end-of-life
`src/main/webapp/WEB-INF/appengine-web.xml` targets the App Engine standard `java8` runtime (with `appengine-api-1.0-sdk` 1.9.x and Servlet 3.1), which Google no longer supports, so new deploys are expected to fail. Migrating means moving to a supported runtime (`java17` or `java21`), switching to the Jakarta servlet API, and replacing the legacy bundled-services SDK usage as needed. See Google's guides: [Migrate to Java 17/21 on App Engine](https://cloud.google.com/appengine/docs/standard/java-gen2/runtime) and [Migrating from bundled services](https://cloud.google.com/appengine/migration-center/standard/migrate-to-second-gen/java). Until that is done, treat this repository as a reference/archive of the CodeU project.
