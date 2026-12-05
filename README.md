\# Fake News Detector



A full-stack web app that checks whether a news article looks \*\*real or fake\*\*. A Python machine-learning model does the prediction, and a Java Spring Boot backend adds user login, history and a web page.



\*\*Live demo:\*\* https://fake-news-java-viho.onrender.com

\*\*API docs (Swagger):\*\* https://fake-news-java-viho.onrender.com/swagger-ui.html
https://youtu.be/ivCfeDrvDVs



> Both servers run on a free plan and sleep when idle. The first request can take about 50 seconds.



\## Screenshots



!\[Web page](web-page.png)



!\[Swagger API docs](swagger.png)



\## How it works



```

Browser (HTML page)

&#x20;     |

&#x20;     v

Java Spring Boot backend  --->  Python FastAPI + ML model

(JWT login, history, H2 DB)     (TF-IDF + Logistic Regression)

```



1\. The user signs up and logs in. The backend returns a JWT token.

2\. The user pastes a news article and clicks Check.

3\. The Java backend sends the text to the Python API and gets back a label and a confidence score.

4\. The result is saved in the database and shown in the history table.

5\. If the confidence is below 60%, the page shows "Not sure" instead of a wrong answer.



\## Tech stack



\- \*\*ML:\*\* Python, scikit-learn (TF-IDF + Logistic Regression), trained on the ISOT Fake News dataset

\- \*\*Model API:\*\* FastAPI, deployed on Render

\- \*\*Backend:\*\* Java 25, Spring Boot, Spring Security, JWT (jjwt), Spring Data JPA, H2 database

\- \*\*Docs and tests:\*\* springdoc-openapi (Swagger UI), JUnit 5

\- \*\*Deployment:\*\* Docker, Render (free plan)



\## Results



\- Model accuracy on the ISOT test set: \*\*98.34%\*\*



\## API endpoints



| Method | Endpoint | Login needed | What it does |

|---|---|---|---|

| POST | /api/auth/register | No | Create an account |

| POST | /api/auth/login | No | Get a JWT token |

| POST | /api/check | Yes | Check a news article |

| GET | /api/history | Yes | Last 20 checks |

| GET | /api/health | No | Health check |



\## Run locally



1\. Clone the repo.

2\. Open the `java-backend` folder in Eclipse or IntelliJ, or run `./mvnw spring-boot:run`.

3\. Open http://localhost:8081



\## Limitations



\- \*\*Trained on old US political news (2016-2017).\*\* The model can be unsure about other topics, such as Indian news, festivals or new names.

\- \*\*It judges writing style, not facts.\*\* It cannot check whether an event really happened.

\- \*\*Short texts give weaker results.\*\* A headline alone often gives a result near 50%.

\- \*\*The free servers sleep\*\* when idle, so the first request is slow.

\- \*\*The H2 database is in memory.\*\* History and users are reset when the server restarts.



\## Future work



\- Retrain on newer and more varied news, including Indian sources

\- Use a permanent online database (PostgreSQL)

\- Add deepfake image detection

