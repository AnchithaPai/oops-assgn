public class W8_05 {
    static class StaticNestedClass {
        void display() {
            System.out.println("Inside static nested class method.");
        }
    }
    public static void main(String[] args) {
        W8_05.StaticNestedClass nestedInstance = new W8_05.StaticNestedClass();
        nestedInstance.display();
    }
}

