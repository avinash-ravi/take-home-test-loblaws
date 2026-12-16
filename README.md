# Author History

`GET /api/v1/{author}/history` returns a JSON array with the author's bio first, followed by their article titles in the order HackerRank returns them.

## Run locally

Install JDK 25 and set `JAVA_HOME` to the JDK directory. Open a terminal in the project folder. The Gradle wrapper downloads Gradle and dependencies on the first run.

| Task | macOS or Linux | Windows PowerShell |
| --- | --- | --- |
| Run the tests | `sh gradlew test` | `.\gradlew.bat test` |
| Start the API | `sh gradlew bootRun` | `.\gradlew.bat bootRun` |

Open [http://localhost:8080/api/v1/epaga/history](http://localhost:8080/api/v1/epaga/history) in a browser. Replace `epaga` with another username to try a different author.

A missing bio is skipped. If an article has no title, the API uses `story_title`. If both are blank, it skips that article. An author with no bio or usable titles returns `[]`.

## Known limitations

The app fetches pages from HackerRank one at a time, so a long history can take a while. If a request fails, the API returns HTTP 502 instead of a partial history. The unit tests use a mock client and don't cover pagination over HTTP.

## AI tools

I used AI to get some help for syntaxes with the Java implementation and tests. After recording, I used AI to review the code, simplify error handling, remove unused files and dependencies, add test cases and write this README.


## Note

I skipped on Auth, Persistence, Caching and other such layers in the interest of time and to reduce the complexity and achieve the goal. But all this can be added for a better solution