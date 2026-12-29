# MovieFlix Notification System

- **Name:** Lujain Azzouqa
- **ID:** 202310312
- **Course:** Software Development and Documentation Lab, Dr. Ala Abuthawabeh

## Design pattern: Observer

Users subscribe to genres. When a movie is uploaded, MovieFlix notifies only the users subscribed to its genre.

## UML class diagram

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +subscribe(genre, observer) void
        +unsubscribe(genre, observer) void
        +notifyObservers(movie) void
    }
    class Observer {
        <<interface>>
        +update(movie) void
    }
    class MovieFlix {
        -List movies
        -Map subscribers
        +uploadMovie(movie) void
    }
    class User {
        -String name
        -Subject service
        -Set favorites
        +addFavorite(genre) void
        +removeFavorite(genre) void
        +getFavorites() Set
    }
    class Movie {
        -String name
        -Genre genre
        +getName() String
        +getGenre() Genre
    }
    class Genre {
        <<enumeration>>
        THRILLER
        HORROR
        COMEDY
    }
    Subject <|.. MovieFlix
    Observer <|.. User
    MovieFlix --> "0..*" Observer : subscribers
    User --> "1" Subject : service
    MovieFlix --> "0..*" Movie : movies
    User --> "0..*" Genre : favorites
    Movie --> "1" Genre : genre
```

## How to run

```
javac -d out src/*.java
java -cp out Main
```
