public class W8_04 {
    class InnerClass1 {
        String innerVar1 = "Inner class 1 variable";
        void display() {
         System.out.println("InnerClass1 Method: " + innerVar1);
        }
    }
    class InnerClass2 {
        String innerVar2 = "Inner class 2 variable";
        void display() {
            System.out.println("InnerClass2 Method: " + innerVar2);
        }
    }
public static void main(String[] args) {
        W8_04 outer = new W8_04();
        InnerClass1 inner1 = outer.new InnerClass1();
        InnerClass2 inner2 = outer.new InnerClass2();
        inner1.display();
        inner2.display();
    }
}
