public class TestDice {
    public static void main(){
        dice newDice=new dice();
        boolean[] diceRolls={true,true,true,true,true};
        newDice.diceRoll(diceRolls);
        int[] results=newDice.getResults();
        for(int c=1;c<=5;c++){
            System.out.print(results[c-1]);
        }

        int Score=newDice.checkDice("threeOfAKind");
        System.out.println("\n"+Score);
    }
}
