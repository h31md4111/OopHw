package task4;

public class Main {
    public static void main(String[] args) {
        Aquarium aq1 = new Aquarium();

        Shark shark1 = new Shark();
        aq1.addSeaCreature(shark1);
        aq1.showCreatureBehaviour();

        SeaStar patrick = new SeaStar();
        aq1.addSeaCreature(patrick);
        aq1.showCreatureBehaviour();
    }
}
