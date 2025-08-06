package task7;

public class Main {
    public static void main(String[] args) {
        Disneyland one = new Disneyland();

        Carousel horses1 = new Carousel();
        one.addAttraction(horses1);
        one.attractionDescription();
        one.careForAttraction();

        RollerCoaster rc1 = new RollerCoaster();
        one.addAttraction(rc1);
        one.attractionDescription();
        one.careForAttraction();
    }
}
