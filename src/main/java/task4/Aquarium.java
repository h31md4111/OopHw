package task4;

public class Aquarium {
    private SeaCreature seacreature;

    public void addSeaCreature(SeaCreature seacreature) {
        this.seacreature = seacreature;
    }

    public void showCreatureBehaviour() {
        this.seacreature.behaviour();
    }
}
