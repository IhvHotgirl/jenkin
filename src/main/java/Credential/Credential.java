package Credential;

public class Credential {

    public static String validate(String username, String password) {

        // MUST be first
        if (username == null || password == null) {
            return "Invalid Input";
        }

        if (username.equals("admin") && password.equals("admin123")) {
            return "Login Successful";
        }

        return "Login Failed";
    }
}
