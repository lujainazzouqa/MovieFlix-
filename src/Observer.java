/** Observer: anyone who wants to be told about new movies. */
public interface Observer {
    void update(Movie movie);
}
