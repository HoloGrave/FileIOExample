import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ClientMenu {
    static ArrayList<MediaItem> catalog = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);


    public static void displayMenu(){
        System.out.println(
                "1) List all items\n" +
                "2) Add item (Book/Movie/Album)\n" +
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

    //String because its more versatile than just a simple int
    // we can convert it if need be, which we do
    public static String getInput(){
        String input;
        input = sc.nextLine();
        return input;
    }

    //Does different things depending on the input - TODO
    public static void processInput(int input){
        //1)list all items - TODO
        if(input == 1){
            for(MediaItem item : catalog){
                item.summary();
            }
        }
        //2)add item - DONE
        if(input == 2){
            boolean done = false;
            String id;
            System.out.println("Enter media type (BK/MV/AL):");
            String mediaType = getInput();
            if(mediaType.equals("BK")){
                System.out.println("Enter title:");
                String title = getInput();
                System.out.println("Enter author:");
                String author = getInput();
                System.out.println("Enter year:");
                int year = Integer.parseInt(getInput());
                System.out.println("Enter pages:");
                int pages = Integer.parseInt(getInput());

                //now we need the id to set it as
                String newId = "-1";
                //Check how many of this item is already in the catalog for the id number
                //Add one to that id
                //While not done
                while(!done) {
                    int curId = 1;
                    //go through the catalog looking for book objects in ascending order
                    for(MediaItem item : catalog) {
                        //splitting the id up into its parts
                        String[] parts = item.id.split("-");
                        //as soon as an object is not found once having gone through the entire catalog
                        //if the object is a book and the id number is the same as the slot we are looking for
                        if(parts[0].equals("BK") && Integer.parseInt(parts[1]) == curId ){
                            curId++;
                        }
                        else{
                            //set that id number as the current items id
                            done = true;
                        }
                    }
                    newId = "BK-" + String.format("%03d",curId);
                    catalog.add(new Book(newId,title,author,year,pages));
                    System.out.println("Item added!");
                }
            }
            else if(mediaType.equals("MV")){
                System.out.println("Enter title:");
                String title = getInput();
                System.out.println("Enter director:");
                String director = getInput();
                System.out.println("Enter year:");
                int year = Integer.parseInt(getInput());
                System.out.println("Enter runtime:");
                int runtime = Integer.parseInt(getInput());

                String newId;
                while(!done) {
                    int curId = 1;
                    //go through the catalog looking for book objects in ascending order
                    for(MediaItem item : catalog) {
                        //splitting the id up into its parts
                        String[] parts = item.id.split("-");
                        //as soon as an object is not found once having gone through the entire catalog
                        //if the object is a book and the id number is the same as the slot we are looking for
                        if(parts[0].equals("MV") && Integer.parseInt(parts[1]) == curId){
                            curId++;
                        }
                        else{
                            done = true;
                        }
                    }
                    newId = "MV-" + String.format("%03d",curId);
                    catalog.add(new Movie(newId,title,director,year,runtime));
                    System.out.println("Item added!");
                }
            }
            else if(mediaType.equals("AL")){
                System.out.println("Enter title:");
                String title = getInput();
                System.out.println("Enter artist:");
                String artist = getInput();
                System.out.println("Enter year:");
                int year = Integer.parseInt(getInput());
                System.out.println("Enter tracks:");
                int tracks = Integer.parseInt(getInput());

                String newId;
                while(!done) {
                    int curId = 1;
                    //go through the catalog looking for book objects in ascending order
                    for(MediaItem item : catalog) {
                        //splitting the id up into its parts
                        String[] parts = item.id.split("-");
                        //as soon as an object is not found once having gone through the entire catalog
                        //if the object is a book and the id number is the same as the slot we are looking for
                        if(parts[0].equals("AL") && Integer.parseInt(parts[1]) == curId ){
                            curId++;
                        }
                        else{
                            done = true;
                        }
                    }
                    newId = "AL-" + String.format("%03d",curId);
                    catalog.add(new Album(newId,title,artist,year,tracks));
                    System.out.println("Item added!");
                }
            }
            else{
                System.out.println("Invalid media type");
            }
        }
        //3)save catalog to CSV - DONE
        if(input == 3){
            System.out.println("Saving catalog to CSV...");
            try(BufferedWriter bw = new BufferedWriter(new FileWriter("catalog.csv"))){
                for(MediaItem item : catalog) {
                    bw.write(item.write());
                    bw.newLine();
                }
            }
            catch(Exception e){
                System.out.println("Error writing to file" + e.getMessage());
            }
        }
        //4)export catalog to binary file - DONE
        if(input == 4){
            System.out.println("Exporting catalog to binary file...");
            try(//try with resources
                    FileOutputStream fos = new FileOutputStream("data.bin");
                    ObjectOutputStream is = new ObjectOutputStream(fos)
            ){
                is.writeObject(catalog);
            }
            catch (Exception e) {
                System.out.println("Error writing to file" + e.getMessage());;
            }
        }
    }

}
