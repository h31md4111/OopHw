package task5;

public class Chicken extends FarmAnimal{
    @Override
    void feed() {
        System.out.println("buy corn");
    }

    @Override
    void care() {
        System.out.println("fill plate with corn");
    }

    @Override
    void produce() {
        System.out.println("produced eggs");
    }
}
