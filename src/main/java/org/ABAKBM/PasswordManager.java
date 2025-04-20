/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/20/2025
 * Time: 3:33 PM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: PasswordManager
 *
 * Description: This is a class that stores all the passwords the user adds.
 *
 * ****************************************
 */

package org.ABAKBM;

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

}