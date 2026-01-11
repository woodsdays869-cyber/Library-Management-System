package operation.Impl;

import book.Book;
import book.BookList;
import operation.Update;

import java.util.Scanner;

public class UpdateImpl implements Update {
    @Override
    public void update(BookList bookList) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("修改的书名是:");
        String name=scanner.nextLine();
        System.out.println("修改的价格:");
        int price=scanner.nextInt();

        Book[] books = bookList.getBooks();
        int pos=-1;
        for(int i=0;i< bookList.getUsedSize();i++){
            if(books[i].getName().equals(name)){
                pos=i;
                break;
            }
        }
        if(pos==-1){
            System.out.println("没有这本书！");
        }else{
            books[pos].setPrice(price);
        }
        bookList.setBooks(books);
    }

}
