package task7;

public class Disneyland {

    private Attraction attraction;

    public void addAttraction(Attraction attraction) {
        this.attraction = attraction;
    }

    public void careForAttraction() {
        this.attraction.care();
    }

    public void attractionDescription()
    {
        this.attraction.feelings();
    }}
