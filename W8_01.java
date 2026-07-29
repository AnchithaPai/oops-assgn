public class EvenNumberException extends Exception {
    public EvenNumberException(String message) {
        super(message);
    }
}
public class W8_01 {

    public static void checkNumber(int number) throws EvenNumberException {
        if (number % 2 == 0) {
            throw new EvenNumberException("The number is even: " + number);
        }
        System.out.println("The number is odd: " + number);
    }
    public static void main(String[] args) {
        int testNumber = 4; 
        try {
            checkNumber(testNumber);
        } catch (EvenNumberException e) {
            System.out.println(e.getMessage());
        }
    }
}


 {
    
}
