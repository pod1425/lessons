package lesson19;

public class Main01 {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            System.out.println("Hello");
        };

        runnable.run();
        runnable.run();
        runnable.run();
    }
}
