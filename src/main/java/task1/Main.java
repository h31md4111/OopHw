package task1;

public class Main {
    public static void main(String[] args) {
        Zoo zoo1 = new Zoo();

        Bird bird1 = new Bird();
        zoo1.addAnimal(bird1);
        zoo1.showAnimalBehaviour();

        Elephant elephant1 = new Elephant();
        zoo1.addAnimal(elephant1);
        zoo1.showAnimalBehaviour();
    }
}
