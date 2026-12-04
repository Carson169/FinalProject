public class TestDice {
    public static void main(){
        dice newDice=new dice();
        boolean[] diceRolls={true,true,true,true,true};
        newDice.diceRoll(diceRolls);
        int[] newValues={2,5,2,5,3};
        newDice.setResults(newValues);;
        int[] results=newDice.getResults();
        for(int c=1;c<=5;c++){
            System.out.print(results[c-1]);
        }

        //if(newDice.checkDice("SmallStraight")>0){
            //System.out.print("\nThere is a small straight.");
        //}

        //boolean SmallStraight=false;
        //boolean LargeStraight=false;
        //for(int c=1;c<=5;c++){ //Goes through each result.
            //int target=results[c-1]+1; //Indicates what value to search for.
            //int targetsFound=1;
            //for(int d=1;d<=5;d++){ //For each match it needs to find, it'll go through each value again.
                //boolean targetFound=false;
                //for(int v=1;v<=5;v++){ //For each run through of the previous for loop, we need to actually go and find the target.
                    //if(results[v-1]==target){ //If the value is found, it will print out the value and break out of the loop.
                        //targetFound=true;
                    //}
                //}

                //if(targetFound==true){ //If the target is found, me uptick the target needed and count the match found.
                    //target++;
                    //targetsFound++;
                //}
            //}

            //if(targetsFound>=4){ //If 4 or more matches are found, it is a small straight.
                //SmallStraight=true;
            //}

            //if(targetsFound>=5){ //If 5 or more matches are found, it is a large straight.
                //LargeStraight=true;
            //}
        //}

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
            System.out.print("\nThere is a full house.");
        }

    }
}
