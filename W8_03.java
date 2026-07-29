public class W8_03 {
    public static void main(String[] args) {
        int n1 = 10;
        int n2 = 0;
        int n = 0;
        try {
            n = n1 / n2;
            System.out.println("Result: " + n);
        } 
        catch (ArithmeticException e) {
            System.out.println("arithmetic exception error.");
        }
        finally {
            System.out.println("Finally executed.");
        }
        System.out.println("Program executed after try-catch-finally.");
    }
}
