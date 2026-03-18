import java.util.Scanner;
import java.util.Random;

class Dice {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    public static void main (String[] args){
// java dice problem

  //      Scanner scanner = new Scanner(System.in);
   //     Random random = new Random();

        System.out.print("enter the number of dice : ");
        int numOfDice = scanner.nextInt();
        int total = 0;

        if(numOfDice > 0 ){
            for(int i = 0; i < numOfDice; i++){
                int roll = random.nextInt(1,7);
                System.out.println("your roll is : " + roll);
                printDice(roll);
                total += roll;
            }
            System.out.println("total is " + total);
        }
        else{
            System.out.println("Invalid input choose from 1 and 6 ");
        }



        scanner.close();
    }
    static void printDice(int roll)
    {
        String dice1 = """
                ---------
                |       |
                |   ●   |
                |       |
                ---------
                """;
        String dice2 = """
                ---------
                | ●     |
                |       |
                |     ● |
                ---------
                """;
        String dice3 = """
                ---------
                | ●     |
                |   ●   |
                |     ● |
                ---------
                """;
        String dice4 = """
                ---------
                | ●   ● |
                |       |
                | ●   ● |
                ---------
                """;
        String dice5 = """
                ---------
                | ●   ● |
                |   ●   |
                | ●   ● |
                ---------
                """;
        String dice6 = """
                ---------
                | ● ● ● |
                | ● ● ● |
                | ● ● ● |
                ---------
                """;
        switch (roll)
        {
            case 1->
                System.out.print(dice1);
            case 2->
                System.out.print(dice2);
            case 3->
                System.out.print(dice3);
            case 4->
                System.out.print(dice4);
            case 5->
                System.out.print(dice5);
            case 6->
                System.out.print(dice6);
            default->
                System.out.println("Invalid roll");

        }

//    static void rollDice(int roll){
//
//        switch(roll){
//            case 1:
 //       }

    }
}
