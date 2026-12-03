package lesson20;

public class Main01 {
    public static void main(String[] args) {
        // any hex number
        String s = "21acb9";
        String regex = "^((0x)?|#?)[0-9a-f]+$";

        if (s.matches(regex)) {
            System.out.println("Match!");
        } else {
            System.out.println("No match...");
        }
    }
}
