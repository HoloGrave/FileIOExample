public class Album extends MediaItem{
    String artist;
    int year;
    int trackCount;

    @Override
    public void summary() {
        System.out.printf("ID: %d Title: %s Artist: %s Year: %d Track Count: %d",
                this.id, this.title, this.artist, this.year, this.trackCount);
    }
}
