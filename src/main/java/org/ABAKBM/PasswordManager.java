/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
<<<<<<< HEAD
 * Name: Aiden Kim
 * Date: 4/20/25
 * Time: 2:00 AM
=======
 * Name: Bennett McKeon
 * Date: 4/20/2025
 * Time: 3:33 PM
>>>>>>> main
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: PasswordManager
 *
<<<<<<< HEAD
 * Description:
=======
 * Description: This is a class that stores all the passwords the user adds.
>>>>>>> main
 *
 * ****************************************
 */

package org.ABAKBM;

<<<<<<< HEAD
public class PasswordManager {
    private PasswordGenerator passwordGenerator;
    private PasswordHealthAnalyzer healthAnalyzer;
    private ActivityLogger activityLogger;
    private CategoryManager categoryManager;
    private User currentUser;
    //private AuthenticationSystem authSystem;
    //private EncryptionService encryptionService;
    //private DatabaseManager dbManager;

    public PasswordManager() {
        //initialize components
    }

    public boolean login(String username, String password) {
        return false;
    }

    public void logout() {

    }

    public void addNewPassword(String website, String username, String password, String url, String notes, String category) {

    }

    public void deletePassword(PasswordEntry entry) {

    }

    public void updatePassword(PasswordEntry entry, String newPassword) {

    }

    public String generateNewPassword(int length, boolean useUpper, boolean useLower, boolean useNumbers, boolean useSpecial) {
        return null;
    }

    public void createNewUser(String username, String masterPassword) {

    }

    public String generateHealthReport() {
        return null;
    }
=======
import java.util.HashMap;
import java.util.Map;

public class PasswordManager {
    private final EncryptionStrategy encryptionStrategy;
    private final Map<String, String> passwordStore;


    public PasswordManager(EncryptionStrategy encryptionStrategy){
        this.encryptionStrategy = encryptionStrategy;
        this.passwordStore = new HashMap<>();
    }

    public void addPassword(String username, String password){
        String encryptedPassword = encryptionStrategy.encrypt(password);
        passwordStore.put(username, encryptedPassword);

    }
    public String getPassword(String username) {
        String encryptedPassword = passwordStore.get(username);
        return encryptionStrategy.decrypt(encryptedPassword);
    }

>>>>>>> main
}