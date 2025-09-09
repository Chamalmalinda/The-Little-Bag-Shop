
package ClassPacage;

import java.io.BufferedReader;
import java.io.IOException;

public class UserInfo {
    private String UserName;
    private String Password;
    private String Role; 

    Filesystem fileSystem = new Filesystem("UserInfo.txt");

    public UserInfo() {}

    public UserInfo(String UserName, String Password, String Role) {
        this.UserName = UserName;
        this.Password = Password;
        this.Role = Role;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String Role) {
        this.Role = Role;
    }

    public boolean addNewUser() {
        if (!fileSystem.create_NewFile()) {
            String record = UserName + " " + Password + " " + Role;
            return fileSystem.writeDataToFile(record);
        }
        return false;
    }

    public boolean validateLogin() {
        try {
            String[] words = null;
            BufferedReader bufferedReader = fileSystem.readAFile();
            String user;
            while ((user = bufferedReader.readLine()) != null) {
                words = user.split(" ");
                if (words[0].equals(UserName) && words[1].equals(Password)) {
                    this.setUserName(words[0]);
                    this.setPassword(words[1]);
                    this.setRole(words[2]); // Set the role if login is successful
                    return true;
                }
            }
        } catch (IOException e) {
            System.err.println("Something went wrong validating login: " + e);
            return false;
        }
        return false;
    }

    public static void main(String[] args) {
        // Creating a new user (for example, a cashier)
        UserInfo cashierUser = new UserInfo("malinda", "54321", "Cashier");

        if (cashierUser.addNewUser()) {
            System.out.println("Cashier user added successfully.");
        } else {
            System.out.println("Failed to add cashier user.");
        }

        
        UserInfo managerUser = new UserInfo("chamal", "12345", "Manager");

        if (managerUser.addNewUser()) {
            System.out.println("Manager user added successfully.");
        } else {
            System.out.println("Failed to add manager user.");
        }

        // Validating login for the cashier user
        UserInfo loginCashier = new UserInfo("malinda", "54321", "Cashier");

        if (loginCashier.validateLogin()) {
            System.out.println("Login successful! Welcome, " + loginCashier.getUserName());
            System.out.println("User role: " + loginCashier.getRole());
        } else {
            System.out.println("Invalid username or password for cashier.");
        }

        // Validating login for the manager user
        UserInfo loginManager = new UserInfo("chamal", "12345", "Manager");

        if (loginManager.validateLogin()) {
            System.out.println("Login successful! Welcome, " + loginManager.getUserName());
            System.out.println("User role: " + loginManager.getRole());
        } else {
            System.out.println("Invalid username or password for manager.");
        }
    }
}
