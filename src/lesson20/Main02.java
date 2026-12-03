package lesson20;

public class Main02 {
    public static void main(String[] args) {
        String s = "hS";
        String regex = "[^abc][A-Z]";

        if (s.matches(regex)) {
            System.out.println("Match!");
        } else {
            System.out.println("No match...");
        }
    }
}
