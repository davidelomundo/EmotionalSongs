# EmotionalSongs

EmotionalSongs is a Java project split into a JavaFX client and an RMI-backed server. The server stores data in PostgreSQL through HikariCP, while the client provides the desktop interface for browsing songs, managing playlists, and submitting ratings.

## Project Layout

- `clientES/` - JavaFX desktop client
- `serverES/` - RMI server and database access layer
- `docker/` - Dockerfiles and database bootstrap scripts
- `database/` - ER diagrams, schema notes, and query references
- `doc/` - generated Javadoc output
- `UML/` - application diagrams

## Prerequisites

- Java 17
- Maven 3.8+ for local builds
- Docker and Docker Compose for containerized runs

## Configuration

The application reads runtime settings from environment variables first and falls back to `config.env` when present.

Create a local `config.env` from the provided example:

```bash
cp config.env.example config.env
```

Required values:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `RMI_HOST`
- `RMI_HOSTNAME`

## Run With Docker

The Docker setup starts PostgreSQL and the RMI server. The database is initialized automatically from `docker/postgres/init.sql`.

```bash
docker compose up --build
```

The server exposes:

- RMI registry on `1099`
- exported remote objects on `1100` to `1103`

## Run Locally

Start PostgreSQL separately, set the environment variables above, then launch the server and client from their module directories.

```bash
cd serverES
mvn clean package
java -jar target/server-emotionalsongs-2.0-jar-with-dependencies.jar
```

```bash
cd clientES
mvn clean package
java --module-path "src/main/java/emotionalsongs/resources/libraries/javafx-sdk-20.0.2/lib" \
	--add-modules javafx.controls,javafx.fxml \
	-jar target/client-emotionalsongs-2.0-jar-with-dependencies.jar
```

If you are running the server on a different host, set `RMI_HOST` so the client can reach it.

## Useful Maven Commands

- `mvn clean`
- `mvn compile`
- `mvn exec:java`
- `mvn javadoc:javadoc`
- `mvn package`

## Database

The schema definition lives in `docker/postgres/init.sql` and mirrors the logical model in the `database/` folder. If you need to restore or inspect the schema manually, use the SQL and ER reference files there.

## Notes

- The client UI is built with JavaFX.
- The server exposes its domain objects through Java RMI.
- Generated output under `target/` and `doc/javadoc/` should not be committed.