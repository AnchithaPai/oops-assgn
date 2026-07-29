// 24.	Write a Java program to create an abstract class Bird with abstract methods fly() and makeSound(). Create subclasses Eagle and Hawk that extend the Bird class and implement the respective methods to describe how each bird flies and makes a sound.

abstract class Bird {
    abstract void fly();
    abstract void makeSound();
}
class Eagle extends Bird {
    public void fly() {
        System.out.println("Eagle:Daunting...");
    }
    public void makeSound() {
        System.out.println("a series of high-pitched whistling or piping notes.");
    }
}
class Hawk extends Bird {
    public void fly() {
        System.out.println("Hawk:it spirals up on one thermal and then glides downward toward the next thermal.");
    }
    public void makeSound() {
            System.out.println("hoarse, screaming kee-eeeee-arr.");
        }
    }   
    class jc24 {
        public static void main(String[] args) {
            System.out.println("Anchitha CSE-C 23256");
            Eagle e1 = new Eagle();
            e1.fly();
            e1.makeSound();
            Hawk h1 = new Hawk();
            h1.fly();
            h1.makeSound();
        }
    }
    