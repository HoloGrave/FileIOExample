import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Writer;

public class Main {
    public static void main(String[] args) {
        //--Code used to create the initial catalog file--
        /*
        Book a = new Book("BK-001", "Rainbow's End", "Vernor Vinge",2006,368);
        Movie b = new Movie("MV-001","Evil Dead 2","Sam Raimi",1987,84);
        Album c = new Album("AL-001","Astro-Creep 2000","White Zombie",1985,11);
        MediaItem[] catalog = {a,b,c};

        try(BufferedWriter bw = new BufferedWriter(new FileWriter("catalog.csv"))) {
            for(MediaItem item : catalog) {
                bw.write(item.write());
                bw.newLine();
            }
        }
        catch(Exception e){
            System.out.println("Error writing to file" + e.getMessage());
        }
        */

        //--Beginning of program--
        ClientMenu.loadCatalog();
        //while input != 0
        int inputA = -1;
        Boolean done = false;
        while (inputA != 0) {
            ClientMenu.displayMenu();
            //try needed due to attempting to parse a string to an int
            //any letters will cause an exception to be thrown
            try {
                inputA = Integer.parseInt(ClientMenu.getInput());
                ClientMenu.processInput(inputA);
            }
            catch(Exception e){
                System.out.println("Invalid input. Please try again.");
            }

            //Ask if user wants to exit
            while (!done && inputA == 0) {
                System.out.println("Are you sure you want to exit? (Y/N)");
                String inputB = ClientMenu.getInput();

                if (inputB.equals("Y") || inputB.equals("y")) {
                    System.out.println("Goodbye!");
                    done = true;
                } else if (inputB.equals("N") || inputB.equals("n")) {
                    inputA = -1;
                } else {
                    System.out.println("Invalid input. Please try again.");
                }

            }
        }
    }
}