import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Class to clean up main and contains all the functionality for the program and console menu
 * Contains a bunch of static methods so you don't need to create an instance of the class to use them
 * Also opens a scanner when it is created so you don't have to create one yourself
 */
public class ClientMenu {
    static ArrayList<MediaItem> catalog = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);


    /**
     * Displays the menu to the user
     */
    public static void displayMenu(){
        System.out.println(
                "1) List all items\n" +
                "2) Add item (Book/Movie/Album)\n" +
                "3) Save catalog to CSV\n" +
                "4) Export catalog to binary file (catalog.bin)\n" +
                "0) Exit");
    };


    /**
     * Loads the catalog from a CSV file "catalog.csv" into the catalog ArrayList
     */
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

    /**
     * Gets the input from the user and returns it as a string<br>
     * Honestly realizing probably wasnt really neccessary but oh well<br>
     * @return String input of the next line the user enters. input = sc.nextLine()
     */
    public static String getInput(){
        String input;
        input = sc.nextLine();
        return input;
    }

    /**
     * Processes the input from the user and does the appropriate action
     * 1) list all items currently in the catalog arraylist<br>
     * 2) series of prompts to the user to create an object and adds it to the catalog arraylist<br>
     * 3) save catalog arraylist to a CSV file<br>
     * 4) export catalog arraylist to binary file<Br>
     * 0) Is not handled here but rather in main
     * @param input Requires an integer input from 1-4
     */
    public static void processInput(int input){
        //1)list all items
        if(input == 1){
            for(MediaItem item : catalog){
                item.summary();
            }
        }
        //2)add item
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
