package task6;

public class Main {
    public static void main(String[] args) {
        BotanicGarden first = new BotanicGarden();

        Cactus cactus1 = new Cactus();
        first.addPlant(cactus1);
        first.careForPlant();

        Orchid orchid1 = new Orchid();
        first.addPlant(orchid1);
        first.careForPlant();
    }
}
