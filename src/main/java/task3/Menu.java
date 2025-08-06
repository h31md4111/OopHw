package task3;

import java.util.List;

public class Menu {
 private Dish dish;

    public void addToDishList(Dish dish) {
     this.dish = dish;
    }

    public void showMenu() {
     this.dish.showDescription();
    }
}
