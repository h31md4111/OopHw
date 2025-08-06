package task8;

public class Main {
    public static void main(String[] args) {
        Museum mus1 = new Museum();

        Manuscript man1 = new Manuscript();
        mus1.addExhibit(man1);
        mus1.care();
        mus1.showDescription();

        Sculpture sc1 = new Sculpture();
        mus1.addExhibit(sc1);
        mus1.care();
        mus1.showDescription();
    }
}
