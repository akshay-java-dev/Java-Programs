
public class PasswordValidation {
    public static void main(String[] args) {

        String password = "Java@123";

        String regex =
            "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])"
            + "(?=.*[@#$%!]).{8,}$";

        if (password.matches(regex)) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
        }
    }
}
