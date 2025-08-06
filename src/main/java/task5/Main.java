package task5;

public class Main {
    public static void main(String[] args) {
        Farm farm1 = new Farm();

        Cow cow1 = new Cow();
        farm1.addFarmanimal(cow1);
        farm1.serviceAnimal();

        Chicken chicken1 = new Chicken();
        farm1.addFarmanimal(chicken1);
        farm1.serviceAnimal();
    }
}
