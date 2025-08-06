package task2;

public class Cat extends Pet implements Playable{
    @Override
    void eat() {
        System.out.println("Cats prefer to eat wet food");
    }

    @Override
    public void play() {
        System.out.println("Cats prefer to play with plastic mouse");
    }
}
