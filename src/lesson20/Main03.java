package lesson20;

public class Main03 {
    public static void main(String[] args) {

        String s = "+38 (096) 131-56-78";
        s = s.replace(" ", "")
                .replace("-", "")
                .replace("(", "")
                .replace(")", "");
        System.out.println(s);

        String regex = "^(\\+38)?0(50|63|67|68|93|95|96|98)[0-9]{7}$";

        if (s.matches(regex)) {
            System.out.println("Match!");
        } else {
            System.out.println("No match...");
        }
    }
}
