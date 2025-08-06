package task3;

public class Main {
    public static void main(String[] args) {

        Menu menu1 = new Menu();

        Drink drink1 = new Drink();
        menu1.addToDishList(drink1);
        menu1.showMenu();

        HotDish hd1 = new HotDish();
        menu1.addToDishList(hd1);
        menu1.showMenu();

    }
}
