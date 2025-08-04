package labprograms;

public class CheckingEmailFormat {
    public static void main(String[] args) {
        String email = "skhussain0245@gmail.com";

        if (email.contains("@")) {
            System.out.println("Valid email");
        } else {
            System.out.println("Invalid email");
        }
    }
}
