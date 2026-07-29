// 6.	Write a Java program that reads two floating-point numbers and tests whether they are the same up to three decimal places (Use Conditional Statements).
// Ex: Sample Input
// Input floating-point number: 25.586
// Input floating-point another number: 25.589
// Expected Output :
// They are different

import java.util.Scanner;
class jc4{
    public static void main(String[]args){
        System.out.println("Anchitha.R.Pai CSE-C 23256");
        Scanner input=new Scanner(System.in);//taking inputo
        System.out.println("Input floating-point number: ");
        double f1 =input.nextDouble();
        System.out.println("Input another floating-point number: ");
        double f2 =input.nextDouble();
        boolean same = Math.abs(f1 - f2)< 0.001;	
        if(same){
            System.out.println("The two floating-point numbers are the same up to three decimal places.");
        }
        else{
            System.out.println("The two floating-point numbers are not the same up to three decimal places.");

        }
    }
}

