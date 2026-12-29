import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Concrete Subject: stores the movies and the subscribers of each genre. */
public class MovieFlix implements Subject {
    private final List<Movie> movies = new ArrayList<>();
    private final Map<Genre, Set<Observer>> subscribers = new EnumMap<>(Genre.class);

    public MovieFlix() {
        for (Genre genre : Genre.values()) {
            subscribers.put(genre, new LinkedHashSet<>());
        }
    }

    @Override
    public void subscribe(Genre genre, Observer observer) {
        subscribers.get(genre).add(observer);
    }

    @Override
    public void unsubscribe(Genre genre, Observer observer) {
        subscribers.get(genre).remove(observer);
    }

    /** Notifies only the observers subscribed to the movie's genre. */
    @Override
    public void notifyObservers(Movie movie) {
        for (Observer observer : new ArrayList<>(subscribers.get(movie.getGenre()))) {
            observer.update(movie);
        }
    }

    /** Adding a movie automatically triggers the notifications. */
    public void uploadMovie(Movie movie) {
        movies.add(movie);
        System.out.println("\n[MovieFlix] New movie uploaded: "
                + movie.getName() + " (" + movie.getGenre() + ")");
        notifyObservers(movie);
    }
}
