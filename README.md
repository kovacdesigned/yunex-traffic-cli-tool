# Traffic intersections CLI tool

A simple command-line tool to maintain persistent data about traffic intersections. 
Each intersection is uniquely identified by an ID and a name, the name consists of two streets delimited by slash character.

## How to build
To compile the project and create a runnable JAR file with all dependencies, run:

- mvn clean package

## How to Run
The application is located in the target/ directory after the build.
### Commands to use:

List all items
- java -jar target/my-app-jar-with-dependencies.jar --list-items

Create a new intersection
-  java -jar target/my-app-jar-with-dependencies.jar --create 8190 "Zvonarka / Dornych"

Delete an existing intersection
- java -jar target/my-app-jar-with-dependencies.jar --delete 8190