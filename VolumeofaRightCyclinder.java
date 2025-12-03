package lecture01;

import java.util.Scanner;

public class VolumeofaRightCyclinder {
	
	public static final double PI = 3.14;
		
	public static void main(String[] args) {
			// TODO Auto-generated method stub
		Scanner key = new Scanner(System.in);
			
		System.out.println("Enter the radius (in inches) of the cyclinder:");
		
		double radius = key.nextDouble();
		
		System.out.println("Enter the height (in inches) of the cyclinder:");
		double height = key.nextDouble();
		
		double volume = PI * Math.pow(radius,2) * height;
		
		System.out.println("Volume = "+volume+" cubic inches");
	
	}
}
