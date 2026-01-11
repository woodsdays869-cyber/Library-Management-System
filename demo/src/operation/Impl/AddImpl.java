package operation.Impl;


import book.Book;
import book.BookList;
import operation.Add;

import java.util.Scanner;

public class AddImpl implements Add {
    @Override
    public void add(BookList bookList) {

        //1.创建关于书的信息
        Book book = new Book();
        Scanner scanner = new Scanner(System.in);
        System.out.println("请写出你想添加的书籍信息：");
        System.out.print("书名：");
        String name=scanner.nextLine();
        System.out.print("作者：");
        String author=scanner.nextLine();
        System.out.print("类型:");
        String type=scanner.nextLine();
        System.out.print("价格:" );
        int price=scanner.nextInt();
        book.setName(name);
        book.setAuthor(author);
        book.setPrice(price);
        book.setType(type);

        //2.添加新书籍
        Book[] books = bookList.getBooks();
        int usedSize = bookList.getUsedSize();
        books[usedSize]=book;
        bookList.setBooks(books);
        bookList.setUsedSize(usedSize+1);
        System.out.println("添加书籍成功！");
    }
}
