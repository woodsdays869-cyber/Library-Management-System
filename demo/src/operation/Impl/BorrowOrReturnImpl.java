package operation.Impl;

import book.Book;
import book.BookList;
import operation.BorrowOrReturn;

import java.util.Scanner;

public class BorrowOrReturnImpl implements BorrowOrReturn {
    @Override
    public void Borrow(BookList bookList) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请你输入借阅的书名：");
        String name=scanner.nextLine();
        Book[] books = bookList.getBooks();
        int flag=-1;
        for(int i=0;i<bookList.getUsedSize();i++){
            if(books[i].getName().equals(name)){
                flag=i;
                if(!books[i].isBorrowed()){
                    books[i].setBorrowed(true);
                    System.out.println("借阅成功！");
                    return;
                }else{
                    System.out.println("这本书已经被借走了！");
                    return;
                }
            }
        }
        if(flag==-1){
            System.out.println("没有这本书！");
        }
    }

    @Override
    public void Return(BookList bookList) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请你输入归还的书名：");
        String name=scanner.nextLine();
        Book[] books = bookList.getBooks();
        int flag=-1;
        for(int i=0;i<bookList.getUsedSize();i++){
            if(books[i].getName().equals(name)){
                flag=i;
                if(books[i].isBorrowed()==true){
                    books[i].setBorrowed(false);
                    System.out.println("归还成功！");
                    return;
                }
                else {
                    System.out.println("这本书存在，你无法归还！");
                }
            }
        }
        if(flag==-1){
            System.out.println("没有这本书！");
        }
    }

}
