// 16.	creating one superclass Animal and three subclasses, Herbivores, Carnivores, and Omnivores. Subclasses extend the superclass and override its eat() method. Returning the method for the required type of animals. 

class Animal {//16   
    public void eat() {
        System.out.println("Animal eats food.");
    }
}
class Herbivores extends Animal {   
    @Override
    public void eat() {
        System.out.println("Herbivores eat plants.");
    }
}
class Carnivores extends Animal {
    @Override
    public void eat() {
        System.out.println("Carnivores eat other animals.");
    }
}
class Omnivores extends Animal {
    @Override
    public void eat() {
        System.out.println("Omnivores eat both plants and animals.");
    }
}
public class jc14 {
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256");
        Herbivores herbivore = new Herbivores();
        Carnivores carnivore = new Carnivores();
        Omnivores omnivore = new Omnivores();
        System.out.print("Herbivore: ");
        herbivore.eat();
        System.out.print("Carnivore: ");
        carnivore.eat();
        System.out.print("Omnivore: ");
        omnivore.eat();
    }
}
