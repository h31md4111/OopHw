package task8;

public class Sculpture extends Exhibit{
    @Override
    void history() {
        System.out.println("old sculpture");
    }

    @Override
    void care() {
        System.out.println("Need to be fixed periodically");
    }
}
