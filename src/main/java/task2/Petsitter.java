package task2;

public class Petsitter {
    private Pet pet;

    public void addPet(Pet pet) {
        this.pet = pet;
    }

    public void interactWithPet() {
        if (pet instanceof Playable) {
            ((Playable) pet).play();
            pet.eat();
        } else if (pet instanceof Walkable) {
            ((Walkable) pet).walk();
            pet.eat();
        }
    }
}
