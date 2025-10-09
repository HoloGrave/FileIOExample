/**
 * Child class of MediaItem<br>
 * Details a Book item
 */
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

    /**
     * Prints out the details of the book with "|" character's seperating them<br>
     * Example: "ID: 123456789 |Title: My Book |Author: Authry |Year: 2020 |Page Count: 100|"<br>
     */
    @Override
    public void summary() {
        System.out.printf("ID: %s |Title: %s |Author: %s |Year: %d |Page Count: %d |\n",
                this.id, this.title, this.author, this.year, this.pageCount);
    }

    /**
     * For formatting the data to be written to a CSV file<br>
     * @return String id,String title,String author,int year,int pageCount
     */
    @Override
    public String write(){
        String result = String.format("%s,%s,%s,%d,%d",this.id,this.title,this.author,this.year,this.pageCount);
        return result;}
}
