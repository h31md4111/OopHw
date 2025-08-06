package task1;

public class Zoo {
    private Animal animal;

    public void addAnimal(Animal animal) {
        this.animal = animal;
    }

    public void showAnimalBehaviour() {
        System.out.println(this.animal +" behaviour is: ");
        System.out.println(" animal movement behavior: ");
        this.animal.startMovement();
        System.out.println(" animal make sound behaviour: ");
        this.animal.makeSound();
    }
}
