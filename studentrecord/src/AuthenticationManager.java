import java.util.ArrayList;
import java.util.List;

public class AuthenticationManager {
    private List<User> users;
    private User currentUser;

    public AuthenticationManager() {
        users = new ArrayList<>();
        loadDefaultUsers();
    }

    private void loadDefaultUsers() {
        users.add(new User("admin", "admin123", "Administrator", "Admin"));
        users.add(new User("teacher", "teacher123", "Seila", "Teacher"));
        users.add(new User("staff", "staff123", "Chanthou", "Staff"));
    }

    public boolean authenticate(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && 
                user.getPassword().equals(password)) {
                currentUser = user;
                return true;
            }
        }
        return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}
