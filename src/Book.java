public class Book extends MediaItem{
    String author;
    int year;
    int pageCount;

    public Book(String id, String title,String author, int year, int pageCount) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.pageCount = pageCount;
    }

    @Override
    public void summary() {
        System.out.printf("ID: %s |Title: %s |Author: %s |Year: %d |Page Count: %d |\n",
                this.id, this.title, this.author, this.year, this.pageCount);
    }
    @Override
    public String write(){
        String result = String.format("%s,%s,%s,%d,%d",this.id,this.title,this.author,this.year,this.pageCount);
        return result;}
}
