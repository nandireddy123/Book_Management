
package main;

import Controller.BookController;
import View.BookManagerView;

public class BookManagerApp {
    public static void main(String[] args) {
        BookController controller = new BookController();
        BookManagerView view = new BookManagerView(controller);
        view.displayMenu();
    }
}
