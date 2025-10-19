package quiz_system;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;
import java.util.Scanner;

public class UserManager {
    private static final String USER_FILE = "src/main/resources/users.json";

    public static User login() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your username: ");
        String uname = sc.nextLine();
        System.out.print("Enter your password: ");
        String pass = sc.nextLine();

        JSONParser parser = new JSONParser();

        try (FileReader reader = new FileReader(USER_FILE)) {
            JSONArray users = (JSONArray) parser.parse(reader);
            for (Object obj : users) {
                JSONObject u = (JSONObject) obj;
                String username = (String) u.get("username");
                String password = (String) u.get("password");
                String role = (String) u.get("role");

                if (uname.equals(username) && pass.equals(password)) {
                    return new User(username, password, role);
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading users.json: " + e.getMessage());
        }

        System.out.println("Invalid username or password!");
        return null;
    }
}
