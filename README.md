[README.md](https://github.com/user-attachments/files/37085769/README.md)
# Equipment lending

Tracks shared equipment and who has borrowed it. Users add, edit and delete items, lend them and mark them returned.

## Authors and contributions
| Name | Student ID | Contribution |
|---|---|---|
| TODO | TODO | TODO |
| TODO | TODO | TODO |

## Architecture
Browser (HTML/JS) → REST controller (Spring Boot) → JPA repository → H2 file database (`./data`).

One table, `item`: `id`, `name`, `category`, `borrower` (empty means available).

## Run
With Java 17+ and Maven: `mvn spring-boot:run`

Or with Docker:

    docker build -t lending .
    docker run -p 8080:8080 -v lending-data:/app/data lending

Open http://localhost:8080

## API
| Method | Path | Purpose |
|---|---|---|
| GET | /api/items | List items |
| GET | /api/items/{id} | Get one item |
| POST | /api/items | Create |
| PUT | /api/items/{id} | Update |
| DELETE | /api/items/{id} | Delete |
| POST | /api/items/{id}/borrow | Lend (409 if already borrowed) |
| POST | /api/items/{id}/return | Return |

    curl -X POST localhost:8080/api/items -H "Content-Type: application/json" -d '{"name":"Projector","category":"AV"}'
    curl -X POST localhost:8080/api/items/1/borrow -H "Content-Type: application/json" -d '{"borrower":"Anna"}'

## Screenshots
TODO: add images of the running app from `docs/screenshots/`.

## Demonstration
TODO: deployment URL, or the reproducible demonstration agreed with the lecturer (run steps above).
