package packages.a;
// i'm able to use method written in package b inside package a through this import statement
// packages.b.Message.message ==> this is the path where message method exist
import static packages.b.Message.message;

public class Greetings {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        message();
    }
}
