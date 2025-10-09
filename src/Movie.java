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

    @Override
    public void summary() {
        System.out.printf("ID: %s |Title: %s |Director: %s |Year: %d |Runtime in Minutes: %d| \n",
                this.id, this.title, this.director, this.year, this.runtimeMinutes);
    }
    @Override
    public String write(){
        String result = String.format("%s,%s,%s,%d,%d",this.id,this.title,this.director,this.year,this.runtimeMinutes);
        return result;}
}
