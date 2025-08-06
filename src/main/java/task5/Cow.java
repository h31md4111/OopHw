package task5;

public class Cow extends FarmAnimal{
    @Override
    void feed() {
        System.out.println("find some grass field");
    }

    @Override
    void care() {
        System.out.println("walk to grass field");
    }

    @Override
    void produce() {
        System.out.println("produced milk");
    }
}
