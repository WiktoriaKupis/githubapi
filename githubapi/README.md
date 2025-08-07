# GitHub Repositories API

Aplikacja REST stworzona w Java 21 + Spring Boot 3.5, która:

- Pobiera wszystkie repozytoria danego użytkownika GitHuba
- Pomija repozytoria typu fork
- Zwraca listę branchy i SHA ostatniego commita

---

## Jak uruchomić

W terminalu uruchom:

./mvnw spring-boot:run


lub jeśli masz Mavena globalnie zainstalowanego:

mvn spring-boot:run


Aplikacja będzie dostępna pod adresem:  
`http://localhost:8080`

---

## Endpoint

GET /repositories/{username}


### Przykład

GET http://localhost:8080/repositories/octocat


---

## Przykładowa odpowiedź (200 OK)

```json
[
  {
    "repositoryName": "Hello-World",
    "ownerLogin": "octocat",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "6dcb09b..."
      }
    ]
  }
]

Przykładowa odpowiedź (404 - użytkownik nie istnieje)

{
  "status": 404,
  "message": "User not found"
}

Technologie

    Java 21

    Spring Boot 3.5.4

    Maven

    Spring Web + WebClient

    REST API

Testowanie

Możesz przetestować działanie API za pomocą:

    Postman / Insomnia

    curl w terminalu:

curl http://localhost:8080/repositories/octocat

Uwagi

    Repozytoria typu fork są pomijane.

    Nie stosowano paginacji.

    Obsługiwany jest tylko happy path + przypadek braku użytkownika (404).

    Nie użyto WebFlux jako pełnego frameworka (jedynie WebClient).

