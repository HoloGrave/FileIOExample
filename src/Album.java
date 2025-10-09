/**
 * Child class of MediaItem<br>
 * Details an Album item
 */
public class Album extends MediaItem{
    String artist;
    int year;
    int trackCount;

    public Album(String id, String title,String artist, int year, int trackCount) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.year = year;
        this.trackCount = trackCount;
    }

    /**
     * Prints out the details of the album with "|" character's seperating them<br>
     * Example: "ID: 123456789 |Title: My Album |Artist: Artsy |Year: 2020 |Track Count: 10|"<br>
     */
    @Override
    public void summary() {
        System.out.printf("ID: %s |Title: %s |Artist: %s |Year: %d |Track Count: %d| \n",
                this.id, this.title, this.artist, this.year, this.trackCount);
    }

    /**
     * For formatting the data to be written to a CSV file<br>
     * @return String id,String title,String artist,int year,int trackCount
     */
    @Override
    public String write(){
        String result = String.format("%s,%s,%s,%d,%d",this.id,this.title,this.artist,this.year,this.trackCount);
        return result;}
}
