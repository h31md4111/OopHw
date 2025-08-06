package task1;

public class Elephant extends Animal{
    @Override
    void makeSound() {
        System.out.println("tuuu");
    }

    @Override
    void startMovement() {
        System.out.println("start slowly walking");
    }
}
