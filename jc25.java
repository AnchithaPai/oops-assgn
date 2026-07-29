// 25.	Write a Java program to create an interface Playable with a method play() that takes no arguments and returns void. Create three classes Football, Volleyball, and Basketball that implement the Playable interface and override the play() method to play the respective sports.

interface Playable {
    void play();
}
class Football implements Playable {
    @Override
    public void play() {
        System.out.println("playing football...");
    }
}
class Volleyball implements Playable {
    @Override
    public void play() {
        System.out.println("playing volleyball...");
    }
}
class Basketball implements Playable {
    @Override
    public void play() {
        System.out.println("playing basketball...");
    }
}
class jc25 {
    public static void main(String[] args) {
        System.out.println("Anchitha CSE-C 23256");
        Football f1 = new Football();
        Volleyball v1 = new Volleyball();
        Basketball b1 = new Basketball();
        f1.play();
        v1.play();
        b1.play();
    }
}
