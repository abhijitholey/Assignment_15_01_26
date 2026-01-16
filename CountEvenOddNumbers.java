package com.Assignment;
import java.util.Scanner;
public class CountEvenOddNumbers {
	public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        //Taking user input to get dimensions of a  matrix
            System.out.println("Enter the Number of rows: ");
            int r = input.nextInt();
	        System.out.println("Enter the Number of columns: "); 
	        int c = input.nextInt();

	        int[][] data = new int[r][c];
	        
	        // Fill the matrix elements
	        System.out.println("Enter the Elements of a matrix one by one: ");
	        for (int i = 0; i < r; i++) {
	            for (int j = 0; j < c; j++) {
	                data[i][j] = input.nextInt();
	            }
	        }

	        processAndPrint(data, r, c);
	        
	        input.close();
	    }

	    // Separate the logic 
	    public static void processAndPrint(int[][] m, int rowSize, int colSize) {
	        int evens = 0;
	        int odds = 0;

	        for (int i = 0; i < rowSize; i++) {
	            for (int j = 0; j < colSize; j++) {
	                // Check the element is even or odd
	                if (m[i][j] % 2 == 0) {
	                    evens++;
	                } else {
	                    odds++;
	                }
	            }
	        }

	        System.out.println("Even = " + evens);
	        System.out.println("Odd = " + odds);
	    }
	}


