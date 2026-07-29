// 4.	Write a Java program that takes a number from the user and generates an integer between 1 and 7. It displays the weekday name (Use Conditional Statements).
// Ex: Sample Input
// Input number: 3
// Expected Output :
// Wednesday

import java.util.Scanner;
public class jc2 {
    public static void main(String[]args){
            System.out.println("Anchitha.R.Pai CSE-C 23256");
            Scanner input = new Scanner(System.in);
            System.out.print("Input number: ");
            int x = input.nextInt();
            System.out.print("the day is: ");
            if(x==1) {
            System.out.println("sunday");
            }
            else if(x==2){
            System.out.println("monday");
            }
            else if(x==3){
            System.out.println("tuesday");
            }
            else if(x==4){
            System.out.println("wednesday");
            }
            else if(x==5){
            System.out.println("thursday");
            }
            else if(x==6){
            System.out.println("friday");
            }
            else if(x==7){
            System.out.println("saturday");
            }    
            else{
            System.out.println("enter valid number");
            }
    }
    
}

