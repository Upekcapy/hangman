import java.util.Objects;

public class Hangman implements IHangman{

    private static final stats player = new stats();
    private boolean quit = false;
    
    // set quit to true
    public void setQuitTrue(){
        this.quit = true;
    }


    // start of program
    @Override
    public void start(){
        System.out.println("Lets play Hangman!");
        Menu menu = new Menu(this, player);
        
        menu.open();
        //System.out.println(quit);
        if (quit == false && equals(this)){
            Engine engine = new Engine(1, this, player);
            engine.start(menu.getWord(), menu.getMode());
        }
        
        
        

        
    }

    // keeps the difficulty
    public void playAgain(int mode, stats statistics){
        Menu menu = new Menu(mode, this, player);

        menu.open();
        

        if (quit == false){
            Engine engine = new Engine(menu.getMode(), this, player);
            engine.start(menu.getWord(), menu.getMode());
        }
        

    }


    // displaying stats and ending of program
    @Override
    public void exitGame(stats userInfo){

        displayStats(userInfo);
        
        System.out.println("\nHave a good day!");
    }


    // displaying stats
    private void displayStats(stats userInfo){

        System.out.println("\nDisplaying Player Stats: \n");

        System.out.print("Total Wins: ");
        System.out.println(userInfo.getWins());

        System.out.print("Total Loses: ");
        System.out.println(userInfo.getLoses());

        System.out.print("Total Games: ");
        System.out.println(userInfo.getTotalGames());

        System.out.print("Win Rate: ");
        System.out.println(userInfo.getWinPercent() + "%");

    }


    // checking if anohter instance of that object has already been created
    @Override
    public boolean equals(Object o) {
        
        if (this == o) return true;
        
        
        if (o == null || getClass() != o.getClass()) return false;
        
        
        Hangman hangman = (Hangman) o;
        return quit == hangman.quit; 
        
    }

    @Override
    public int hashCode() {
        
        return Objects.hash(quit);
    }








}