package task3;

public class Drink extends Dish{
    private int volume = 100;

    @Override
    void showDescription() {
        System.out.println("drink with the volume " + this.volume);
    }
}
