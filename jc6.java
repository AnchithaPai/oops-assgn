// 8.	Write a Java program that reads a positive integer and count the number of digits the number (less than ten billion) has (Use Conditional Statements).
// Ex: Sample Output
// Input an integer number less than ten billion: 125463
// Expected Output :
// Number of digits in the number: 6

import java.util.Scanner;
class jc6{
    public static void main(String[]args){
        System.out.println("Anchitha CSE-C 23256");
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number: ");
        long num = input.nextLong();
        if(num>0 && num< 10000000000L){
            int count = 0;
	            while(num>0){
                num /= 10;
                count++;
            }
            System.out.println("The number has" + count + "digits");
        }
         else{
            System.out.println("invalid input.Please enter a positive number less than ten billion.");
        }
    }
}

