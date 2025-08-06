package task5;

public class Farm {

   private FarmAnimal farmanimal;

    public void addFarmanimal(FarmAnimal farmanimal) {
        this.farmanimal = farmanimal;
    }

    public void serviceAnimal() {
        this.farmanimal.feed();
        this.farmanimal.care();
        this.farmanimal.produce();
    }
}
