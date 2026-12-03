public class TestDice {
    public static void main(){
        dice newDice=new dice();
        boolean[] diceRolls={true,true,true,true,true};
        newDice.diceRoll(diceRolls);
        int[] newValues={1,1,1,1,2};
        newDice.setResults(newValues);;
        int[] results=newDice.getResults();
        for(int c=1;c<=5;c++){
            System.out.print(results[c-1]);
        }

        //if(newDice.checkDice("SmallStraight")>0){
            //System.out.print("\nThere is a small straight.");
        //}

        String outcome="SmallStraight";
        for(int c=1;c<=5;c++){
            
        }
    }
}
