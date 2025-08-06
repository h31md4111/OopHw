package task3;

public class HotDish extends Dish {
    private int temperature = 50;

    @Override
    void showDescription() {
        System.out.println("Hot dish with the temperature " + this.temperature);
    }
}
