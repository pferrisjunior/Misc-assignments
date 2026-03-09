import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;
/**
 * Imports and converts usernames and passwords into a Hashmap
 *
 */
public class UserPassword {

    HashMap<String, String> userPassword = new HashMap<String, String>();
    private String s;
    private String user;
    private String pass;
    private Scanner filer;

    /**
     * grabs the passwords file then converts it into a hashmap that can be used to check for valid users
     * @throws FileNotFoundException Throws this exception if the passwords file cannot be found.
     */
    protected UserPassword() throws FileNotFoundException {
        File file = new File("src\\passwords.txt");
        filer = new Scanner(file);
        while (filer.hasNext()) {
            s = filer.nextLine().toLowerCase();
            if (s.contains("user:".toLowerCase())) {
                user = s.replace("user:", "").strip();
            }
            if (s.contains("password:".toLowerCase())) {
                pass = s.replace("password:", "").strip();
                System.out.println();
            }
            if (user != null || pass != null){
                userPassword.put(user,pass);
            }
        }
        userPassword.put("teacher", "secretpassword");
        userPassword.put("Paul", "superpassword");
        userPassword.put("Caleb", "password3");
        filer.close();
    }

    /**
     * Returns the username and password file converted to a map
     * @return returns userPassword map
     */
    HashMap getLogin() {
        return userPassword;
    }

}