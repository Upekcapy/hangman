public class stats{

    private int wins = 0;
    private int loses = 0;
    private int totalGames = 0;
    private double winPercent;

    // setters:
    public void updateWins(){
        updatetotalGames();
        wins++;
        
        // System.out.println(wins);
        // System.out.println(totalGames);
        // System.out.println((wins/totalGames)*100);
        


        updatewinPercent(((double)wins/(double)totalGames)*100);
    }

    public void updateloses(){
        updatetotalGames();
        loses++;
        
        // System.out.println(wins);
        // System.out.println(totalGames);

        if (totalGames != 0){
            updatewinPercent(((double)wins/(double)totalGames)*100);
        }
        

        
        

    }


    // honestly idk y i created a seperate method for this but sure. could of just directly made it into the answer but yeh looks tryhard/cool>?
    private int updatetotalGames(){

        return totalGames++;
    }

    private double updatewinPercent(double wp){
        

        return winPercent = wp;
    }




    // getters:
    public double getWinPercent(){
        return winPercent;
    }

    public int getTotalGames(){
        return totalGames;
    }

    public int getWins(){
        return wins;
    }

    public int getLoses(){
        return loses;
    }


}