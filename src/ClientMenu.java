import javax.print.attribute.standard.Media;

public class ClientMenu {
    int input;
    MediaItem[] catalog;


    //Displays the menu - DONE
    public void displayMenu(){
        System.out.println(
                "1) List all items\n" +
                "2) Add item (Book/Movie/Album\n" +
                "3) Save catalog to CSV\n" +
                "4) Export catalog to binary file (catalog.bin)\n" +
                "0) Exit");
    };

    //Attempt to load the catalog from a file - TODO
    public void loadCatalog(){

    }

    //Gets input from the user and returns it - TODO
    public int getInput(){
        int input = -1;
        return input;
    }

    //Does different things depending on the input - TODO
    public void processInput(int input){
        //1)list all items - TODO
        //2)add item - TODO
        //3)save catalog to CSV - TODO
        //4)export catalog to binary file - TODO
        //no need for 0 as it will be handled in main
    }

}
