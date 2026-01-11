import book.BookList;
import operation.Impl.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookList bookList = new BookList();
        boolean flag=true;
        while(flag){
            System.out.println("欢迎来到图书管理系统！");
            System.out.println("请选择您的身份！1.管理员 2.借阅者 0.退出");
            int a=scanner.nextInt();
            switch (a){
                case 1:
                    System.out.println("请选择你的操作：");
                    System.out.println("1.新增书籍");
                    System.out.println("2.删除书籍");
                    System.out.println("3.修改书籍价格");
                    System.out.println("4.查找书籍");
                    int b=scanner.nextInt();
                    switch (b){
                        case 1: new AddImpl().add(bookList);break;
                        case 2: new DelImpl().del(bookList);break;
                        case 3: new UpdateImpl().update(bookList);break;
                        case 4: new FindImpl().find(bookList);break;
                    }
                    break;
                case 2:
                    System.out.println("请选择你的操作:");
                    System.out.println("1.查找书籍");
                    System.out.println("2.借书");
                    System.out.println("3.还书");
                    int c=scanner.nextInt();
                    switch (c){
                        case 1:new FindImpl().find(bookList);break;
                        case 2:new BorrowOrReturnImpl().Borrow(bookList);break;
                        case 3:new BorrowOrReturnImpl().Return(bookList);break;
                    }
                    break;
                case 0:
                    System.out.println("退出程序");
                    flag=false;
            }
        }
    }
}