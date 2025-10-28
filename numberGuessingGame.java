package project;
import java.util.Scanner;
import java.util.Random;
public class numberGuessingGame {
    public static void game(){

        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to number guessing game!");
        System.out.println("System.out.println(I'm thinking of a number between 1 and 100)");

        Random r=new Random();
        int num=r.nextInt(100)+1;       
        
        boolean flag=false;
        int attempts=0;
        while(flag!=true){
            if(attempts==10){
                System.out.println("Sorry you are out of move!");
                break;
            }
            System.out.println("Enter a number b/w 1-100");
            attempts++;
        
            int guess=sc.nextInt();
            if(guess>num){
                System.out.println("Too high! Try again.");
            }
            else if(guess<num){
                System.out.println("Too low! Try again.");
            }
            else{
                System.out.println("Congratulations! You guessed the number in "+ attempts + " attempts.");
                flag=true;
            }
        }
        
    }

    public static void main(String[] args) {
        game();
    }
    
}
