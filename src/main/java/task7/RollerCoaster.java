package task7;

public class RollerCoaster extends Attraction{
    @Override
    void feelings() {
        System.out.println("High feelings because of high speed and height");
    }

    @Override
    void care() {
        System.out.println("Need to inspect the rails, clean the seats");
    }
}
