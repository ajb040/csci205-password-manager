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

import java.util.HashMap;
import java.util.Map;

public class PasswordManager {
    public boolean login = false;
    private String MasterPassword;
    private String MasterUsername;

    private Map<String, String> passwordStore;

    public PasswordManager() {
        passwordStore = new HashMap<>();
    }

    public void addPassword(String website, String password) {
        passwordStore.put(website, password);
    }

    public String getPassword(String website) {
        return passwordStore.get(website);
    }

    public void removePassword(String website) {
        passwordStore.remove(website);
    }

    public boolean hasPassword(String website) {
        return passwordStore.containsKey(website);
    }

    public void updatePassword(String website, String newPassword) {
        if (passwordStore.containsKey(website)) {
            passwordStore.put(website, newPassword);
        } else {
            System.out.println("No password found for the specified website.");
        }
    }


}