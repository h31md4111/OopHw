package task1;

public class Bird extends Animal{
    @Override
    void makeSound() {
        System.out.println("chik-chirik");
    }

    @Override
    void startMovement() {
        System.out.println("start flying");
    }
}
