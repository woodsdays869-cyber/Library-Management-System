package operation.Impl;

import book.Book;
import book.BookList;
import operation.Find;

import java.util.Scanner;

public class FindImpl implements Find {
    @Override
    public void find(BookList bookList) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("查找的书名");
        String name=scanner.nextLine();
        Book[] books = bookList.getBooks();
        int flag=-1;
        for(int i=0;i< bookList.getUsedSize();i++){
            if(books[i].getName().equals(name)){
                System.out.println(books[i].toString());
                return;
            }
        }
        if(flag==-1){
            System.out.println("没找到书籍！");
        }
    }


}
