
// 10.	Write a Java program to display the following character rhombus structure.
// Ex: Sample Output
// Input the number: 7
// Expected Output :                                  
//       A                                                  
//      ABA                                                 
//     ABCBA                                                
//    ABCDCBA                                               
//   ABCDEDCBA                                              
//  ABCDEFEDCBA                                             
// ABCDEFGFEDCBA                                            
//  ABCDEFEDCBA                                             
//   ABCDEDCBA                                              
//    ABCDCBA                                               
//     ABCBA                                                
//      ABA                                                 
//       A 
import java.util.Scanner;
public class jc8 {
    public static void main(String[] args) { //10
        System.out.println("Anchitha CSE-C 23052");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input the number: ");
        int n = scanner.nextInt();
        // Print upper half
        for (int i = 0; i < n; i++) {
            // Spaces
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }          
            // Characters
            for (int j = 0; j <= i; j++) {
                System.out.print((char) ('A' + j));
            }            
            // Characters in reverse order
            for (int j = i - 1; j >= 0; j--) {
                System.out.print((char) ('A' + j));
            }
            	System.out.println();
        }     
        // Print lower half
        for (int i = n - 2; i >= 0; i--) {
            // Spaces
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }       
            // Characters
            for (int j = 0; j <= i; j++) {
                System.out.print((char) ('A' + j));
            }          
            // Characters in reverse order
            for (int j = i - 1; j >= 0; j--) {
                System.out.print((char) ('A' + j));
            }         
            System.out.println();
        }     
        scanner.close();
    }
}
