/** Demo of the MovieFlix notification system. */
public class Main {
    public static void main(String[] args) {
        MovieFlix movieFlix = new MovieFlix();

        User ahmad = new User("Ahmad", movieFlix);
        User sara = new User("Sara", movieFlix);
        User omar = new User("Omar", movieFlix);

        // Users select one or more favorite genres
        ahmad.addFavorite(Genre.HORROR);
        ahmad.addFavorite(Genre.THRILLER);
        sara.addFavorite(Genre.COMEDY);
        omar.addFavorite(Genre.HORROR);

        movieFlix.uploadMovie(new Movie("The Dark House", Genre.HORROR));  // Ahmad, Omar
        movieFlix.uploadMovie(new Movie("Funny Days", Genre.COMEDY));      // Sara

        // Users update their favorites
        System.out.println("\n-- Ahmad removes HORROR, Sara adds HORROR --");
        ahmad.removeFavorite(Genre.HORROR);
        sara.addFavorite(Genre.HORROR);

        movieFlix.uploadMovie(new Movie("Night Shadows", Genre.HORROR));   // Omar, Sara
        movieFlix.uploadMovie(new Movie("Last Minute", Genre.THRILLER));   // Ahmad
    }
}
