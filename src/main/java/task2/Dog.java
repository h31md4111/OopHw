package task2;

public class Dog extends Pet implements Walkable{
    @Override
    void eat() {
        System.out.println("Dogs prefer to eat non-wet food");
    }

    @Override
    public void walk() {
        System.out.println("Dogs prefer to walk in some park");
    }
}
