import java.util.EnumSet;
import java.util.Set;

/** Concrete Observer: a user who can change favorite genres at any time. */
public class User implements Observer {
    private final String name;
    private final Subject service;
    private final Set<Genre> favorites = EnumSet.noneOf(Genre.class);

    public User(String name, Subject service) {
        this.name = name;
        this.service = service;
    }

    public void addFavorite(Genre genre) {
        favorites.add(genre);
        service.subscribe(genre, this);
    }

    public void removeFavorite(Genre genre) {
        favorites.remove(genre);
        service.unsubscribe(genre, this);
    }

    public Set<Genre> getFavorites() {
        return EnumSet.copyOf(favorites);
    }

    @Override
    public void update(Movie movie) {
        System.out.println("  Notification to " + name + ": new "
                + movie.getGenre() + " movie \"" + movie.getName() + "\"");
    }
}
