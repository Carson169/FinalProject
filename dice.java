import java.util.Random;

public class dice {
    public int[] results={0,0,0,0,0};
    private Random rand=new Random();
    private int yahtzees=0;

    public void resetDice(){ //Resets dice results to 0.
        results=new int[]{0,0,0,0,0};
    }

    public void diceRoll(boolean[] toRoll){ //Rolls only dice labeled as "true" withing the array of booleans (EX: if value 1 is "true", reroll the first value of the results array).
        if(toRoll.length==5){
            for(int c=1;c<=5;c++){
                boolean roll=toRoll[c-1]; //Obtains the boolean for whether or not the current result should be rerolled.
                if(roll){
                    results[c-1]=rand.nextInt(1,7);
                }
            }
        }
    }

    public void setResults(int[] newResults){ //DO NOT INCLUDE THIS IN THE SLIDES
        boolean valid=true;
        if(newResults.length==5){
            for(int c=1;c<=5;c++){
                if(newResults[c-1]>6&&newResults[c-1]<1){
                    valid=false;
                }
            }
        }else{
            valid=false;
        }

        if(valid==true){
            results=newResults;
        }
    }

    public int[] getResults(){ //Grants easy access to the results array.
        return results;
    }

    public String getIcon(int val){ //Grants easy access to dice emojis (⚀⚁⚂⚃⚄⚅).
        if(val==1){
            return "⚀";
        }else if(val==2){
            return "⚁";
        }else if(val==3){
            return "⚂";
        }else if(val==4){
            return "⚃";
        }else if(val==5){
            return "⚄";
        }else if(val==6){
            return "⚅";
        }else{
            return "?";
        }
    }

    public void displayResults(){ //Displays the current dice results on the terminal.
        String msg="Results:";
        for(int c=1;c<=5;c++){
            int val=results[c-1];
            msg=msg+" "+val;
        }
        System.out.println("\n"+msg);
    }

    public int getYahtzees(){ //Grants easy access to the number of yahtzees scored.
        return yahtzees;
    }

    //ones, twos, three, fours, fives, sizes
    //ThreeOfAKind, FourOfAKind
    //Yahtzee
    //SmallStraight, LargeStraight
    //FullHouse
    //Chance
    public int checkDice(String outcome){
        if(outcome.equals("ThreeOfAKind") || outcome.equals("FourOfAKind") || outcome.equals("Yahtzee")){ //Checks how many dice you have of the same kind.
            for(int c=1;c<=5;c++){
                int matches=1;
                for(int v=1;v<=5;v++){
                    if(v!=c && results[v-1]==results[c-1]){
                        matches+=1;
                    }
                }
                if(results[0] != 0)
                {
                    if(matches>=3 && outcome.equals("ThreeOfAKind")){
                        return results[0]+results[1]+results[2]+results[3]+results[4]; //Returns the sum of all the results.
                    }

                    if(matches>=4 && outcome.equals("FourOfAKind")){
                        return results[0]+results[1]+results[2]+results[3]+results[4]; //Returns the sum of all the results.
                    }

                    if(matches==5 && outcome.equals("Yahtzee")){
                        yahtzees+=1;
                        if(yahtzees>1){
                            return 100;
                        }else{
                            return 50;
                        }
                    }
                }
            }

            return 0;
        }else if(outcome.equals("SmallStraight") || outcome.equals("LargeStraight")){
            for(int c=1;c<=5;c++){ //Goes through each result.
                int target=results[c-1]+1; //Indicates what value to search for.
                int targetsFound=1;
                for(int d=1;d<=5;d++){ //For each match it needs to find, it'll go through each value again.
                    boolean targetFound=false;
                    for(int v=1;v<=5;v++){ //For each run through of the previous for loop, we need to actually go and find the target.
                        if(results[v-1]==target){ //If the value is found, it will print out the value and break out of the loop.
                            targetFound=true;
                        }
                    }

                    if(targetFound==true){ //If the target is found, we uptick the target needed and count the match found.
                        target++;
                        targetsFound++;
                    }
                }

                if(targetsFound>=4 && outcome.equals("SmallStraight")){ //If 4 or more matches are found, it is a small straight.
                    return 30;
                }

                if(targetsFound>=5 && outcome.equals("LargeStraight")){ //If 5 or more matches are found, it is a large straight.
                    return 40;
                }
            }

            return 0;
        }else if(outcome.equals("ones") || outcome.equals("twos") || outcome.equals("threes") || outcome.equals("fours") || outcome.equals("fives") || outcome.equals("sixes")){
            int target=1; //Figures out which number we're looking to add up.
            if(outcome.equals("ones")){
                target=1;
            }else if(outcome.equals("twos")){
                target=2;
            }else if(outcome.equals("threes")){
                target=3;
            }else if(outcome.equals("fours")){
                target=4;
            }else if(outcome.equals("fives")){
                target=5;
            }else if(outcome.equals("sixes")){
                target=6;
            }

            int total=0; //The sum of all the valid dice.
            for(int c=1;c<=5;c++){
                if(results[c-1]==target){ //Figures out if the value is equivalent to the target value.
                    total+=target; //Adds to the total.
                }
            }

            return total;
        }else if(outcome.equals("Chance")){
            return results[0]+results[1]+results[2]+results[3]+results[4]; //Returns the sum of all the results.
        }else if(outcome.equals("FullHouse")){
            boolean fullHouse=false;
            for(int c=1;c<=5;c++){
                int target=results[c-1];
                int matches=0;
                for(int v=1;v<=5;v++){
                    if(results[v-1]==target){
                        matches++;
                    }
                }

                if(matches==2 || matches==3){
                    for(int d=1;d<=5;d++){
                        int dTarget=results[d-1];
                        int dMatches=0;
                        for(int t=1;t<=5;t++){
                            if(results[t-1]==dTarget){
                                dMatches++;
                            }
                        }

                        if(matches==2 && dMatches==3 || matches==3 && dMatches==2){
                            fullHouse=true;
                        }
                    }
                }
            }

            if(fullHouse==true){
                return 25;
            }

            return 0;
        }else{
            return 0;
        }
    }
}