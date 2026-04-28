

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Engine extends Menu{
    private final Scanner scanner = new Scanner(System.in);
    private static final int LIVES = 8;
    private static final Hangman hang = new Hangman();
    private final ArrayList<Character> charList = new ArrayList<>(Arrays.asList('a','b','c','d','e','f','g','h','i','j','k','l','o','m','n','p','q','r','s','t','u','v','w','x','y','z'));
    

    

    private final String[] arr = new String[LIVES]; // I tech could just put 8 directly but incase I which to change lives

    // Constructor, getting/using the same object created in hangman rather than creating a new one and insta intializing my string array.

    public Engine(int modee, Hangman hang, stats player){
        super(modee, hang, player);
        this.arr[7] = Hangman1();
        this.arr[6] = Hangman2();
        this.arr[5] = Hangman3();
        this.arr[4] = Hangman4();
        this.arr[3] = Hangman5();
        this.arr[2] = Hangman6();
        this.arr[1] = Hangman7();
        this.arr[0] = Hangman8();
    }



    // The actual game functionallity:

    public void start(String word, int mode){
        System.out.println("So you think your good at hangman-to righhhhhhhhtttttttttt beta GGGGGG!!!>????");
        

        // System.out.println(word);
        // System.out.println(mode);


        char[] letters = createBlank(word);
        char[] arrChar = createCharArr(word);
        
        String display = toDisplay(letters);

        // System.out.println(letters);
        // System.out.println(display);


        int lives = 7;

        
        System.out.println(arr[lives]);
        System.out.println(display);


        while (lives > 0){

            char letter = checkChar();
            updateCharList(letter);



            boolean rightWrong = checkCorrect(letter,arrChar);

            //System.out.println(Arrays.toString(arrChar));

            if (rightWrong == false){
                
                lives--;
            }
            else{
                
                letters = updateChar(letter, arrChar, letters);
            }


            System.out.println(arr[lives]);

            if (rightWrong == true){
                System.out.println("Correct!");
            }
            else{
                System.out.println("Wrong!");
            }

            display = toDisplay(letters);
            System.out.println(display);

            // display letters that could be used still:
            System.out.println(this);

            // switch(lives){
            //     case 7 -> {
            //         Hangman1();
                    
            //     }
            //     case 6 -> {
            //         Hangman2();
            //     }
            //     case 5 -> {
            //         Hangman3();
            //     }
            //     case 4 -> {
            //         Hangman4();
            //     }
            //     case 3 -> {
            //         Hangman5();
            //     }
            //     case 2 -> {
            //         Hangman6();
            //     }
            //     case 1 -> {
            //         Hangman7();
            //     }
            //     default -> {
            //         Hangman8();
            //     }
            // }

            


            if (word.equals(display.replaceAll(" ", ""))){
                System.out.println("You win!");
                player.updateWins();
                break;
            }





        } // end of while loop


        if (lives == 0){
            System.out.println("You lost...");
            System.out.println("The word was: " + word + "!");
            player.updateloses();
        }


        
        hang.playAgain(mode, player);




        // Hangman5();
        // Hangman6();
        // Hangman7();
        // Hangman8();
    }

    // Overriding toString method
    @Override
    public String toString() { 
        return "List of Letters Available: " + this.charList;
    }


    // My private methods to use to help me:




    private String toDisplay(char[] arr){
        String toDisplay = "";

        for (char e: arr){
            toDisplay += e + " ";
        }

        return toDisplay;
    }

    private char[] createBlank(String word){
        int wordLength = word.length();


        char[] letters = new char[wordLength];

        

        
        for (int i = 0; i < wordLength; i++){

            letters[i] = '_';
        }

        return letters;
    }

    private char[] createCharArr(String word){
        int wordLength = word.length();


        char[] letters = new char[wordLength];

        

        
        for (int i = 0; i < wordLength; i++){

            letters[i] = word.charAt(i);
        }

        return letters;
    }

    private boolean checkCorrect(char letter, char[] letters){
        
        for (int i = 0; i < letters.length; i++){
            if (letter == letters[i]){
                return true;
            }
        }
        return false;

    }

    private char[] updateChar(char letter, char[] charArr, char[] letters){

        for (int i = 0; i < charArr.length; i++){
            if (letter == charArr[i]){
                letters[i] = letter;
            }
        }

        return letters;
    }

    private char checkChar(){

        boolean Error = true;
        String userGuess = "";

        while (Error){
            try {
                System.out.print("Enter the character you'd like to guess: ");
                userGuess = scanner.nextLine();
                if (userGuess.length() > 1){
                    throw new Exception("Error! A single character should only be inputed! Please try again!");
                }
                else if(userGuess.length() == 0){
                    throw new Exception("Error! Cannot enter nothing! Please try again!");
                }
                else if(alreadyGuessed(Character.toLowerCase(userGuess.charAt(0)))){
                    throw new Exception("Error! You already guessed that! Please try again!");
                }
                
                // gets skipped over when exception is calleed
                Error = false;

                

            } catch (Exception e) {
                System.out.println(e + "cap");
            }
            // System.out.println(Error);
            
        }
        System.out.println("\n");
        char letter = userGuess.charAt(0);

        return letter;

    }
    
    // Arraylist methods for my use: 

    // private ArrayList<Character> getCharList(){
    //     return this.charList;
    // }

    private boolean alreadyGuessed(char c){

        System.out.println(this.charList);
        for (Character chr : this.charList) {

            if(chr == c){
                return false;
            }

        }


        return true;
    }

    private void updateCharList(char e){

        
        charList.remove(Character.valueOf(e));
    }

    

    




    // My beautiful hangman drawings using println (changed so that i store them in sting array):

    private String Hangman1(){
        String cap = "";
        
        cap += "-----------------------------------------\n";
        cap += "-                                       -\n";
        cap += "-                                       -\n";
        cap += "-                                       -\n";
        cap += "-                                       -\n";
        cap += "-                                       -\n";
        cap += "-                                       -\n";
        cap += "-                                       -\n";
        cap += "-----------------------------------------\n";
        return cap;
    }

    private String Hangman2(){
        String cap = "";
        cap +="-----------------------------------------\n";
        cap +="-                    |                  -\n";
        cap +="-                    |                  -\n";
        cap +="-                                       -\n";
        cap +="-                                       -\n";
        cap +="-                                       -\n";
        cap +="-                                       -\n";
        cap +="-                                       -\n";
        cap +="-----------------------------------------\n";
        return cap;
    }
    private String Hangman3(){
        String cap = "";
        cap+="-----------------------------------------\n";
        cap+="-                    |                  -\n";
        cap+="-                    |                  -\n";
        cap+="-                    O                  -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-----------------------------------------\n";
        return cap;
    }
    private String Hangman4(){
        String cap = "";
        cap+="-----------------------------------------\n";
        cap+="-                    |                  -\n";
        cap+="-                    |                  -\n";
        cap+="-                    O                  -\n";
        cap+="-                    |                  -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-----------------------------------------\n";
        return cap;
    }
    private String Hangman5(){
        String cap = "";
        cap+="-----------------------------------------\n";
        cap+="-                    |                  -\n";
        cap+="-                    |                  -\n";
        cap+="-                    O                  -\n";
        cap+="-                    |/                 -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-----------------------------------------\n";
        return cap;
    }
    private String Hangman6(){
        String cap = "";
        cap+="-----------------------------------------\n";
        cap+="-                    |                  -\n";
        cap+="-                    |                  -\n";
        cap+="-                    O                  -\n";
        cap+="-                   \\|/                 -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-----------------------------------------\n";
        return cap;
    }
    private String Hangman7(){
        String cap = "";
        cap+="-----------------------------------------\n";
        cap+="-                    |                  -\n";
        cap+="-                    |                  -\n";
        cap+="-                    O                  -\n";
        cap+="-                   \\|/                 -\n";
        cap+="-                   /                   -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-----------------------------------------\n";
        return cap;
        
    }
    private String Hangman8(){
        String cap = "";
        cap+="-----------------------------------------\n";
        cap+="-                    |                  -\n";
        cap+="-                    |                  -\n";
        cap+="-                    O                  -\n";
        cap+="-                   \\|/                 -\n";
        cap+="-                   / \\                 -\n";
        cap+="-                                       -\n";
        cap+="-                                       -\n";
        cap+="-----------------------------------------\n";
        return cap;
    }













}
