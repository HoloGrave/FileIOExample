/**
 * Child class of MediaItem<br>
 * Details a Movie item
 */
public class Movie extends MediaItem{
    String director;
    int year;
    int runtimeMinutes;

    public Movie(String id, String title,String director, int year, int runtimeMinutes) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.year = year;
        this.runtimeMinutes = runtimeMinutes;
    }

    /**
     * Prints out the details of the movie with "|" character's seperating them<br>
     * Example "ID: 123456789 |Title: My Movie |Director: Directy |Year: 2020 |Runtime in Minutes: 120|"<br>
     */
    @Override
    public void summary() {
        System.out.printf("ID: %s |Title: %s |Director: %s |Year: %d |Runtime in Minutes: %d| \n",
                this.id, this.title, this.director, this.year, this.runtimeMinutes);
    }

    /**
     * For formatting the data to be written to a CSV file<br>
     * @return String id,String title,String director,int year,int runtimeMinutes
     */
    @Override
    public String write(){
        String result = String.format("%s,%s,%s,%d,%d",this.id,this.title,this.director,this.year,this.runtimeMinutes);
        return result;}
}
