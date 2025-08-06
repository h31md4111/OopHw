package task2;

public class Main {
    public static void main(String[] args) {
        Petsitter petr = new Petsitter();

        Cat cat1 = new Cat();
        petr.addPet(cat1);
        petr.interactWithPet();

        Dog dog1 = new Dog();
        petr.addPet(dog1);
        petr.interactWithPet();
    }
}
