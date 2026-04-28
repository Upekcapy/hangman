public class ProjectOneTester  {
    /*
    Student Number: 501387838
    Name: Upek Perera

    Problem Description:
    I intented to make a simple game of hangman in java. I added a few things such as 
    a menu which includes a diffculty selector. It allows you to quit the game and play as well.
    When play is hit, it starts the actual game of hangman. One unknown word randomly generated (I just used a string array. I don't think it's that serious to make it auto generate a word...).
    And you have 7 lives or guesses in other words. After win/lose, prompt the user with the menu again.
    I also added a stats class to keep track of how many wins/loses and overall winrate of the player.
    
    So I was kind of learning OOP as I made the project and its incredibaly messy to the point that I have to remake it to be a proper project.
    No time for that and its not that serious but now I feel like I could make it way more simplified and not create objects unnessesarrily when recreating or making new projects.
    
    also it wasnt me who put final on lots of varibables and objects it was just complaining so i did quick fix on it...
    so if some r not needed then blame the vscode idk

    */
    

    public static void main(String[] args) {
        Hangman game = new Hangman();

        game.start();
        /*
        Things to do:
        Add arraylist to be letters that can still be used.
        Interface stuff
        Contructor overloading
        Override toString() and equals()
        toString can be the stats written in raw form or iodk
        equals can be idk
        read project description there was more xd
        
        
        */
    }
}
