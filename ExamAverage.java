package lecture3;

import java.util.Scanner;

public class ExamAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner key = new Scanner(System.in);
		

		String response = "";
		
		do {
			
			int gradeCounter = 0;
			double sum = 0, avg = 0;
					
			System.out.println("Enter the grades whose average you want to calculate. Enter a negative number once done");
			
			double grade = key.nextDouble();
			
			while(grade >= 0 && grade <= 100)
			{
				sum += grade;             //sum = sum + grade
				
				gradeCounter++;
				
				grade = key.nextDouble();
			}
			
			if(gradeCounter > 0)
			{
				avg = sum / gradeCounter;
				
			}
			
			System.out.print("Average = ");
			System.out.printf("%.2f\n", avg);
		
			System.out.println("Do you want to calculate the average for another set of grades? Enter \"Yes\" or \"No\":");
			
			response = key.next();
			
		
		}while(response.equalsIgnoreCase("yes"));
		
		System.out.println("Exiting the program");
	}

}
