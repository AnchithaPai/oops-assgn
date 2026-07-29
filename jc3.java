// 5.	Write a Java program to display the multiplication table of a given integer.
// Ex: Sample Input
// Input the number (Table to be calculated) : Input number of terms : 5
// Expected Output :
// 5 X 0 = 0                                                                        
// 5 X 1 = 5                                                                        
// 5 X 2 = 10                                                                       
// 5 X 3 = 15                                                                       
// 5 X 4 = 20                                                                       
// 5 X 5 = 25

import java.util.Scanner;
class jc3{
    public static void main(String[]args){
        System.out.println("Anchitha.R.Pai CSE-C 23256");
        Scanner input = new Scanner(System.in);
        System.out.println("input number : ");
        int n= input.nextInt();
        System.out.println("the table of given input is: ");
        for(int i=0 ;i<=10;i++){
            System.out.print(i+"*"+n +"=");
            System.out.println(i*n);

        }
    }
}
