package task8;

public class Museum {

    private Exhibit exhibit;

    public void addExhibit(Exhibit exhibit) {
        this.exhibit = exhibit;
    }

    public void care() {
        this.exhibit.care();
    }

    public void showDescription() {
        this.exhibit.history();
    }
}
