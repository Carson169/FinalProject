import java.util.Random;

public class dice {
    private int[] results={1,1,1,1,1};
    private Random rand=new Random();
    private int yahtzees=0;

    public void diceRoll(boolean[] toRoll){ //Rolls only dice labeled as "true" withing the array of booleans (EX: if value 1 is "true", reroll the first value of the results array).
        if(toRoll.length==5){
            for(int c=1;c<=5;c++){
                boolean roll=toRoll[c-1]; //Obtains the boolean for whether or not the current result should be rerolled.
                if(roll){
                    results[c-1]=rand.nextInt(1,6);
                }
            }
        }
    }

    public void setResults(int[] newResults){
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
            msg=msg+" "+getIcon(val);
        }
    }

    public int checkDice(String outcome){
        if(outcome=="ThreeOfAKind" || outcome=="FourOfAKind" || outcome=="Yahtzee"){ //Checks how many dice you have of the same kind.
            for(int c=1;c<=5;c++){
                int matches=1;
                for(int v=1;v<=5;v++){
                    if(v!=c && results[v-1]==results[c-1]){
                        matches+=1;
                    }
                }

                if(matches>=3 && outcome=="ThreeOfAKind"){
                    return results[1]+results[2]+results[3]+results[4]+results[5];
                }

                if(matches>=4 && outcome=="FourOfAKind"){
                    return results[1]+results[2]+results[3]+results[4]+results[5];
                }

                if(matches==5 && outcome=="Yahtzee"){
                    yahtzees+=1;
                    if(yahtzees>1){
                        return 100;
                    }else{
                        return 50;
                    }
                }
            }

            return 0;
        }else if(outcome=="SmallStraight" || outcome=="LargeStraight"){
            for(int c=1;c<=5;c++){
                int target=results[c-1]+1;
                int successes=1;
                for(int v=1;v<=5;v++){
                    if(v!=c&&results[v-1]==target){
                        target+=1;
                        successes+=1;
                    }
                }

                if(successes>=4 && outcome=="SmallStraight"){
                    return 30;
                }

                if(successes==5 && outcome=="LargeStraight"){
                    return 40;
                }
            }

            return 0;
        }else if(outcome=="ones" || outcome=="twos" || outcome=="threes" || outcome=="fours" || outcome=="fives" || outcome=="sixes"){
            int target=1; //Figures out which number we're looking to add up.
            if(outcome=="ones"){
                target=1;
            }else if(outcome=="twos"){
                target=2;
            }else if(outcome=="threes"){
                target=3;
            }else if(outcome=="fours"){
                target=4;
            }else if(outcome=="fives"){
                target=5;
            }else if(outcome=="sixes"){
                target=6;
            }

            int total=0; //The sum of all the valid dice.
            for(int c=1;c<=5;c++){
                if(results[c-1]==target){ //Figures out if the value is equivalent to the target value.
                    total+=target; //Adds to the total.
                }
            }

            return total;
        }else if(outcome=="Chance"){
            return results[0]+results[1]+results[2]+results[3]+results[4]; //Returns the sum of all the results.
        }else{
            return 0;
        }
    }

}