import javax.print.attribute.standard.Media;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class ClientMenu {
    static ArrayList<MediaItem> catalog;


    //Displays the menu - DONE
    public static void displayMenu(){
        System.out.println(
                "1) List all items\n" +
                "2) Add item (Book/Movie/Album\n" +
                "3) Save catalog to CSV\n" +
                "4) Export catalog to binary file (catalog.bin)\n" +
                "0) Exit");
    };

    public static void loadCatalog(){
        try (BufferedReader br = new BufferedReader(new FileReader("catalog.csv"))){
            String curLine = br.readLine();
            //while loop to read each line until we reach null
            while(curLine != null) {
                //Split the string up into its part by the delimiter
                String[] parts = curLine.split(",");
                //identify what kind of object it is
                //create the object
                //add the object to the catalog
                if(curLine.startsWith("BK")) {
                    Book bk = new Book(parts[0],parts[1],parts[2],Integer.parseInt(parts[3]),Integer.parseInt(parts[4]));
                    catalog.add(bk);
                }
                else if(curLine.startsWith("MV")) {
                    Movie mv = new Movie(parts[0],parts[1],parts[2],Integer.parseInt(parts[3]),Integer.parseInt(parts[4]));
                    catalog.add(mv);
                }
                else if(curLine.startsWith("AL")) {
                    Album al = new Album(parts[0],parts[1],parts[2],Integer.parseInt(parts[3]),Integer.parseInt(parts[4]));
                    catalog.add(al);
                }
                //read the next line
                curLine = br.readLine();
            }
        }
        catch(Exception e){
            System.out.println("Error reading file in loadCatalog" + e.getMessage());
        }
    }

    //Gets input from the user and returns it - TODO
    //String because its more versatile than just a simple int
    // we can convert it if need be, which we do
    public static String getInput(){
        String input = "-1";

        return input;
    }

    //Does different things depending on the input - TODO
    public static void processInput(int input){
        //1)list all items - TODO
        //2)add item - TODO
        //3)save catalog to CSV - TODO
        //4)export catalog to binary file - TODO
        //no need for 0 as it will be handled in main
    }

}
