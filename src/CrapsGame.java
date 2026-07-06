import java.util.Random;
import java.util.Scanner;

public class CrapsGame
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        Random generator = new Random();
        boolean done = false;
        boolean validContinue = false;
        String endGameDecision = "";


        do
        {
            int die1 = generator.nextInt(6) + 1;
            int die2 = generator.nextInt(6) + 1;
            int sum = die1 + die2;
            System.out.println("Die 1   Die 2   Sum");
            System.out.println("--------------------");

            if(sum == 7 || sum == 11)
            {
                System.out.println("  " + die1 + "       " + die2 + "      " + sum);
                System.out.println("You win with a natural!");
            }
            else if(sum == 2 || sum == 3 || sum == 12)
            {
                System.out.println("  " + die1 + "       " + die2 + "      " + sum);
                System.out.println("You crapped out!");
            }
            else
            {
                int point = sum;
                System.out.println("  " + die1 + "       " + die2 + "      " + sum);
                System.out.println("Point is " + point);

                boolean pointSum = false;
                while(!pointSum)
                {
                    die1 = generator.nextInt(6) + 1;
                    die2 = generator.nextInt(6) + 1;
                    sum = die1 + die2;
                    System.out.println("  " + die1 + "       " + die2 + "      " + sum);

                    if(sum == point)
                    {
                        System.out.println("You made point and win!");
                        pointSum = true;
                    }
                    else if(sum == 7)
                    {
                        System.out.println("You got a 7, you lose!");
                        pointSum = true;
                    }
                    else
                    {
                        System.out.println("Trying for point.");
                        pointSum = false;
                    }
                }
            }

            validContinue = false;
            do
            {
                System.out.print("Do you want to play again? (Y/N): ");
                endGameDecision = in.nextLine();
                if(endGameDecision.equalsIgnoreCase("y"))
                {
                    done = false;
                    validContinue = true;
                }
                else if(endGameDecision.equalsIgnoreCase("n"))
                {
                    done = true;
                    validContinue = true;
                }
                else
                {
                    System.out.println("Invalid input. Please try again.");
                    validContinue = false;
                }
            }while(!validContinue);
        }while(!done);
    }

}
