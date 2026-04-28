
// import javax.swing.JOptionPane;

import java.util.Random;
import java.util.Scanner;

public class Menu{
    private final Hangman hang;
    protected final stats player; // it was complaining for it to be protected no idea y and what it means but it works lmao
    private final Scanner scanner = new Scanner(System.in);
    private int mode = 1; // start with easy difficukty
    private String word;

    // FYI I did use ai to generate the string array of words for each difficlty.
    private final String[] easy = {
    "apple", "banana", "grape", "orange", "peach",
    "pear", "plum", "mango", "melon", "kiwi",
    "chair", "table", "couch", "shelf", "lamp",
    "bread", "cheese", "butter", "cookie", "pizza",
    "tiger", "zebra", "panda", "horse", "sheep",
    "cloud", "rain", "storm", "wind", "snow",
    "happy", "funny", "silly", "brave", "smart",
    "green", "blue", "white", "black", "brown",
    "house", "door", "window", "floor", "roof",
    "river", "ocean", "beach", "island", "forest"
    };
    private final String[] medium = {
    "planet", "guitar", "library", "battery", "diamond",
    "computer", "notebook", "sandwich", "backpack", "calendar",
    "mountain", "language", "picture", "holiday", "airport",
    "football", "elephant", "dinosaur", "umbrella", "telescope",
    "building", "chocolate", "vegetable", "hospital", "internet",
    "software", "hardware", "keyboard", "sunshine", "playground",
    "backyard", "painting", "strategy", "engineer", "scientist",
    "triangle", "rectangle", "adventure", "treasure", "waterfall",
    "volcano", "crocodile", "kangaroo", "alligator", "helicopter",
    "microscope", "astronomy", "chemistry", "electricity", "radiation"
    };
    private final String[] hard = {
    "awkward", "buffalo", "cryptic", "dwarves", "espionage",
    "fuchsia", "gazebo", "hyphen", "ivory", "jukebox",
    "knapsack", "larynx", "mnemonic", "nightclub", "oxygen",
    "pneumonia", "quartz", "rhythm", "sphinx", "transcript",
    "unknown", "vortex", "waltz", "xylophone", "yacht",
    "zephyr", "absurd", "blizzard", "cemetery", "drought",
    "embezzle", "flamingo", "grotesque", "haiku", "iceberg",
    "jackpot", "kilobyte", "luxury", "mystify", "numbskull",
    "onyx", "pixelate", "quadrant", "rogue", "subtle",
    "topaz", "unzip", "voodoo", "whiskey", "zigzag"
    };
    private final String[] GAME = {
    "juxtaposition", "xylophonist", "quizzical", "mnemonics", "ziggurat",
    "zephyrlike", "quintessential", "flabbergasted", "hyperbolic", "cryptography",
    "phosphorescent", "electromagnetic", "mischaracterization", "incomprehensible",
    "institutionalization", "microarchitecture", "spectrophotometer", "bioengineering",
    "neuroplasticity", "thermodynamics", "photosynthesis", "characteristically",
    "disproportionate", "misinterpretation", "counterproductive", "extraordinary",
    "uncharacteristic", "overcomplicated", "indistinguishable", "miscalculation",
    "intercontinental", "misrepresentation", "hyperventilation", "deoxyribonucleic",
    "electroencephalogram", "miscommunication", "subterranean", "metamorphosis",
    "kaleidoscopic", "quasiparticle", "schizophrenia", "whatchamacallit",
    "sesquipedalian", "antidisestablishment", "otorhinolaryngology",
    "spectrofluorometer", "electrocardiogram", "mispronunciation",
    "hyperresponsiveness", "quizzification"
    };










    private final Random randomGen = new Random(); // used to gen word between 0-49 in this case


    // getters:

    public int getMode(){
        return mode;
    }


    public String getWord(){
        return word;
    }

    // mode at 1 = easy 2 = medium 3 = hard 4 = game!

    // constuctor overloading on play again method in Hangman

    public Menu(int modee, Hangman hang, stats player){ // continue set mode on second+ call
        this.mode = modee;
        this.hang = hang;
        this.player = player;
        setMode(mode);
        
    }

    public Menu(Hangman hang, stats player){ 
        this.hang = hang;
        this.player = player;
        setMode(mode);
        
    }

    // Methods to help me:

    public void setMode(int modee){
        mode = modee;
        int randNum = randomGen.nextInt(50); // 0to49
        switch (mode){
            case 1 -> setEasy(randNum);
            case 2 -> setMedium(randNum);
            case 3 -> setHard(randNum);
            case 4 -> setGAME(randNum);
        }
    }


    // setting the word based on difficutly using randomly generated number for index
    private String setEasy(int num){
        return word = easy[num];
    }

    private String setMedium(int num){
        return word = medium[num];
    }

    private String setHard(int num){
        return word = hard[num];
    }

    private String setGAME(int num){
        return word = GAME[num];
    }

    
    // check if its a valid option
    private int validOption(int numberOfOptions){

        boolean error = true;
        int choice = 0;
        while (error) { 
            try {
                System.out.println("Enter an option: ");
                String answer = scanner.nextLine();
                choice = Integer.parseInt(answer);


                if (choice >= 1 && choice <= numberOfOptions){
                    error = false;
                }
                else{
                    System.out.println("Error! Not an option. Please try again!");
                }





            } catch (NumberFormatException e) {
                // System.out.println("Error! Not an option. Please try again!" + e);
                System.out.println("Error! Not an option. Please try again!");
            }
            
        }
        
        return choice;
        
    }


    // The menu:

    public void open(){
        System.out.println("-----------------------------------------");
        System.out.println("-\t\tMain Menu               -");
        System.out.println("-\t\t1. Play                 -");
        System.out.println("-\t\t2. Settings             -");
        System.out.println("-\t\t3. Quit                 -");
        System.out.println("-----------------------------------------");

        

        int userOption = validOption(3);

        switch (userOption) {
            case 1 -> {
                // System.out.println("hi");
                // System.out.println("word: " + getWord());





            }

            case 2 -> settings();

            default -> {
                // player.updateloses();
                // player.updateWins();
                // player.updateWins();
                
                
                hang.setQuitTrue();
                hang.exitGame(player);
                
            }
        }

        // String answer = JOptionPane.showInputDialog("Enter an option: ");
        // JOptionPane.showMessageDialog(null, answer);
        

    }

    // settings for difficulty and/or if they want to go back
    private void settings(){
        System.out.println("-----------------------------------------");
        System.out.println("-\t\tSettings                -");
        System.out.println("-\t\t1. Easy                 -");
        System.out.println("-\t\t2. Medium               -");
        System.out.println("-\t\t3. Hard                 -");
        System.out.println("-\t\t4. GAME                 -");
        System.out.println("-\t\t5. Back                 -");
        System.out.println("-----------------------------------------");


        int option = validOption(5);

        switch(option){
            //set mode easy etc.
            case 1 -> {
                setMode(1);
                open(); 
            }
            case 2 -> {
                setMode(2);
                open(); 
            }
            case 3 -> {
                setMode(3);
                open(); 
            }
            case 4 -> {
                setMode(4);
                open(); 
            }
            default -> open();    
            

                
        }




    }

}
