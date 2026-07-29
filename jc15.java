// 17.	Write a Java program to create an abstract class Animal with an abstract method called sound(). Create subclasses Lion and Tiger that extend the Animal class and implement the sound() method to make a specific sound for each animal. 

abstract class Animal {//17
    public abstract void sound();
    }
    // Subclass Lion
    class Lion extends Animal {  
        @Override
        public void sound() {
            System.out.println("Lion roars.");
        }
    }
    class Tiger extends Animal {
        @Override
        public void sound() {
            System.out.println("Tiger growls.");
        }
    }
    public class jc15 {
        public static void main(String[] args) {
            System.out.println("Anchitha CSE-C 23256");
            Lion lion = new Lion();
            Tiger tiger = new Tiger();
            System.out.print("Lion: ");
            lion.sound();
            System.out.print("Tiger: ");
            tiger.sound();
        }
    }
    