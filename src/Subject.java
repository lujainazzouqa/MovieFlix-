/** Subject: keeps observers per genre and notifies them. */
public interface Subject {
    void subscribe(Genre genre, Observer observer);

    void unsubscribe(Genre genre, Observer observer);

    void notifyObservers(Movie movie);
}
