package comprog;

import java.util.*;

public class progact1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
        Scanner scan = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 integers");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            numbers[i] = scan.nextInt();      
        }
        
        Arrays.sort(numbers);
        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }
        
        System.out.print("Descending order:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        
	}
}


// int number [] = new int [5];
// number [0] = scan.nextInt();
// number [1] = scan.nextInt();
// number [2] = scan.nextInt();
// number [3] = scan.nextInt();
// number [4] = scan.nextInt();
// 
// Arrays.sort (number);
// 
// for (int number = 4; number <= 0; number--)
//
//
//
