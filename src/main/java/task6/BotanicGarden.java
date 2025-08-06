package task6;

public class BotanicGarden {

    private Plant plant;

    public void addPlant(Plant plant) {
        this.plant = plant;
    }

    public void careForPlant(){
        this.plant.care();
    }
}
