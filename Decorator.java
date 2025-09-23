// The "package javaprograms;" line has been removed.
import java.io.*;
import java.util.Scanner;

public class Decorator {
    public static void main(String[] args) {
        ToLowerDecorator l = new LowerCase();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter character:");
        String s = sc.nextLine();
        System.out.println("entered character:" + s);
        l.lower(s);
    }
}