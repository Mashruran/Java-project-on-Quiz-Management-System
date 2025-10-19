package quiz_system;

public class Main {
    public static void main(String[] args) {
        User user = UserManager.login();

        if (user == null) return;

        if (user.getRole().equalsIgnoreCase("admin")) {
            QuizManager.adminPanel();
        } else {
            QuizManager.studentPanel(user.getUsername());
        }
    }
}
