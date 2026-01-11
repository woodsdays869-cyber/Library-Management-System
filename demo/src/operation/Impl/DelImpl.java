package operation.Impl;

import book.Book;
import book.BookList;
import operation.Del;

import java.util.ArrayList;
import java.util.Scanner;

public class DelImpl implements Del {
    @Override
    public void del(BookList bookList) {
        //1.查找相关的书籍
        Scanner scanner = new Scanner(System.in);
        System.out.print("你需要删除的书名是什么：");
        String name=scanner.nextLine();
        Book[] books = bookList.getBooks();
        int pos=-1;
        for(int i=0;i<bookList.getUsedSize();i++){
            if(books[i].getName().equals(name)){
                pos=i;
                break;
            }
        }
        Book[] books1 = new Book[10];
        //2.删除相关的书籍
        if(pos==-1){
            System.out.println("没有找到这本书！");
            return;
        }else{
            for(int i=0;i<bookList.getUsedSize()-1;i++){
               if(i<pos){
                   books1[i]=books[i];
               }
               else
                   books1[i]=books[i+1];
            }
        }
        //把更新后的数组和数字放回b去
        bookList.setBooks(books1);
        bookList.setUsedSize(bookList.getUsedSize()-1);
        System.out.println("书籍已经成功删除！");
    }


}
