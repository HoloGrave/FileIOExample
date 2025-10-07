public class Book extends MediaItem{
    String author;
    int year;
    int pageCount;

    @Override
    public void summary() {
        System.out.printf("ID: %d Title: %s Author: %s Year: %d Page Count: %d",
                this.id, this.title, this.author, this.year, this.pageCount);
    }
}
