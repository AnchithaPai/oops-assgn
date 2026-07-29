//7.  Write a program that accepts three numbers from the user and prints "increasing" if the numbers are in increasing order, "decreasing" if the numbers are in decreasing order, and "Neither increasing or decreasing order" otherwise (Use Conditional Statements).
// Ex: Sample Output
// Input first number: 1524
// Input second number: 2345
// Input third number: 3321
// Expected Output :
// Increasing order

import java.util.Scanner;
class jc5{
    public static void main(String[]args){
        System.out.println("Anchitha CSE-C 23256");
        Scanner input = new Scanner(System.in);
        System.out.println("input first number: ");
        int x= input.nextInt();
        System.out.println("input second number: ");
        int y= input.nextInt();
        System.out.println("input third number: ");
        int z= input.nextInt();
	    if(x>y && y>z){ //conditional
            System.out.println("decreasing");
        }
        else if(x<y && y<z){
            System.out.println("increasing");

        }
        else{
            System.out.println("neither");
        }

    }
}


    

