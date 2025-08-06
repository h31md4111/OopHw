package task8;

public class Manuscript extends Exhibit{
    @Override
    void history() {
        System.out.println("old manuscript");
    }

    @Override
    void care() {
        System.out.println("controllable humidity");
    }
}
