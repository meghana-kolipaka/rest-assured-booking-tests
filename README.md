# REST Assured API Tests – Restful Booker

API test automation for the [Restful Booker](https://restful-booker.herokuapp.com) practice API.

## Tech stack
Java 17, REST Assured, TestNG, Hamcrest, Maven, GitHub Actions

## What is tested
| Area | Checks |
|---|---|
| Health check | API is up |
| Create / Read | POST and GET, response body validation |
| Update | PUT and PATCH with token authentication |
| Delete | DELETE, then confirm 404 |
| Negative | unknown ID, wrong password, missing token, missing fields |

## Run
```
mvn test
```
Reports are generated in `target/surefire-reports`.
