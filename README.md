#### Commandi

- Exec: mvn clean; mvn compile; mvn exec:java;
- Javadoc: mvn javadoc:javadoc; cp -r target/site/apidocs ../doc/javadoc/destination
- Jar client: java --module-path "src/main/java/emotionalsongs/resources/libraries/{platform}/javafx-sdk-20.0.2/lib" --add-modules=javafx.controls,javafx.fxml -jar target/{platform}/client-emotionalsongs-2.0-jar-with-dependencies.jar
- Jar server: java -jar target/server-emotionalsongs-2.0-jar-with-dependencies.jar

#### Doc MVC

https://edencoding.com/mvc-in-javafx/

#### IDE e framework

- Java GUI          https://openjfx.io/index.html
- Music Dataset     https://developer.spotify.com
- Diagramma UML     https://app.diagrams.net
- Diagramma ER      https://erdplus.com/standalone

#### Comando restore database

pg_dump -U davide --no-owner -f backup.sql nomedatabase
psql -U ricky -d emotionalsongs -f /path/to/file/backup.sql

# Account

mariorossi - mario1234
luigibianchi - luigi1234