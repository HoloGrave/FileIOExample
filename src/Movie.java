public class Movie extends MediaItem{
    String director;
    int year;
    int runtimeMinutes;

    @Override
    public void summary() {
        System.out.printf("ID: %d Title: %s Director: %s Year: %d Runtime in Minutes: %d",
                this.id, this.title, this.director, this.year, this.runtimeMinutes);
    }
}
