public class Login {
    private String username = "admin";
    private String password = "1234";

    public boolean authenticate(String user, String pass) {
        if (user == null || pass == null || user.isEmpty() || pass.isEmpty())
            return false;
        return username.equals(user) && password.equals(pass);
    }
}
