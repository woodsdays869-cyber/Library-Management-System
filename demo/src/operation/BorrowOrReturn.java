package operation;

import book.BookList;

public interface BorrowOrReturn {
    void Borrow(BookList bookList);
    void Return(BookList bookList);
}
