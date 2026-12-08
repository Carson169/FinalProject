import java.util.Scanner;
public class TestDice {
    public static void main(){
        
        dice testDice=new dice();
        boolean keepGoing=true;
        int Input=0;
        Scanner newScanner=new Scanner(System.in);
        while (keepGoing==true) {
            System.out.print("1. Reroll dice.\n2. Check outcome\n3. Quit");
            Input=newScanner.nextInt();

            if(Input==1){
                boolean[] table={true,true,true,true,true};
                testDice.diceRoll(table);
                testDice.displayResults();
            }else if(Input==2){
                System.out.println("Enter an outcome:\n");
                String outcome=newScanner.nextLine();
                outcome=newScanner.nextLine();

                System.out.print(testDice.checkDice(outcome)+"\n");
            }else{
                keepGoing=false;
            }
        }

        newScanner.close();

    }
}
