import java.util.Scanner;
public class jc7 {
    public static void main(String[] args) { //9
        System.out.println("Anchitha CSE-C 23256");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Input number of rows: ");
        int rows = scanner.nextInt();
        	for (int i = 0; i < rows; i++) {
            int number = 1;
            System.out.printf("%" + (rows - i) * 2 + "s", "");
            for (int j = 0; j <= i; j++) {
                System.out.printf("%4d", number);
                number = number * (i - j) / (j + 1);
            }
            System.out.println();
        }
        scanner.close();
    }
}

