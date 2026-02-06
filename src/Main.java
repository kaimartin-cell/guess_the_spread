import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random rand = new Random();
        int max = 20;
        int secret = rand.nextInt(1,20);
//        int point = secret;
        int point = rand.nextInt(1,20);



        if (secret == point) {
            System.out.println("Need to generate new number ");
            secret = rand.nextInt(1,max);
            point = rand.nextInt(1,max);
            if(secret == point) {
                System.out.print("I'm bad at generating random numbers. I give up");
                return;
            }
        }

        int spread = Math.abs(secret - point);

        System.out.println("The point is " + point);
        System.out.print("Guess the spread: ");
        int guess = s.nextInt();

        int points = Math.abs(guess - spread);

        if(guess <= spread){
            System.out.println("The secret value was " + secret + " for a spread of " + spread);
            System.out.println("You won " + guess + " points");
        }else if(guess > spread){
            System.out.println("The secret value was " + secret + " for a spread of " + spread);
            System.out.println("You lost " + points + " points");
        }else if (guess == spread){
            System.out.println("You got " + guess + " points");
        }


    }
}