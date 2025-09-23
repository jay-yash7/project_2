// The "package javaprograms;" line has been removed.
import java.lang.*;
import java.io.*;

public class LowerCase implements ToLowerDecorator {
    public void lower(String ch) {
        ch = ch.toLowerCase();
        System.out.println("Lowercase:" + ch);
    }
}