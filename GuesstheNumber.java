package lecture3;

import java.util.Scanner;
import java.util.Random;

public class GuesstheNumber {

	public static final int MAX = 100;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner key = new Scanner(System.in); 
		Random r = new Random();
		
		int secretNumber = r.nextInt(MAX); //0 - 99
		
		boolean correctGuess = false;
		
		System.out.println("I will pick a number between 0 and 99. Can you guess the number?");
		
		while(correctGuess == false)
		{
			System.out.println("Enter your guess:");
			
			int guess = key.nextInt();
			
			if(guess < 0 || guess > 99)
			{
				System.out.println("Invalid value entered");
				System.exit(0);
			}
		
			if(guess > secretNumber)
			{
				System.out.println("Your guess is too high, pick a smaller value");
			}
		
			else if(guess < secretNumber)
			{
				System.out.println("Your guess is too low, pick a larger value");
			}
			else
			{
				System.out.println("Your guess is correct");
				correctGuess = true;
			}
		
		}
	}
}