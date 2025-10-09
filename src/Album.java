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

    @Override
    public void summary() {
        System.out.printf("ID: %s |Title: %s |Artist: %s |Year: %d |Track Count: %d| \n",
                this.id, this.title, this.artist, this.year, this.trackCount);
    }
    @Override
    public String write(){
        String result = String.format("%s,%s,%s,%d,%d",this.id,this.title,this.artist,this.year,this.trackCount);
        return result;}
}
