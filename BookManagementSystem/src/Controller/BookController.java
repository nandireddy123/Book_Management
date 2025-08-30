package Controller;

import java.util.ArrayList;
import java.util.List;
import Model.Book;

public class BookController {
    private List<Book> bookList;

    public BookController() {
        this.bookList = new ArrayList<>();
    }

    public void addBook(Book book) {
        bookList.add(book);
    }

    public void issueBook(int index) {
        if (index >= 0 && index < bookList.size()) {
            Book book = bookList.get(index);
            if (book.isAvailable()) {
                book.setAvailable(false);
            }
        }
    }

    public List<Book> getBookList() {
        return bookList;
    }

	public List<Book> getBookList1() {
		// TODO Auto-generated method stub
		return null;
	}
}
