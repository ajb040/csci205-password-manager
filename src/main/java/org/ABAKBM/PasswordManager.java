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
    private final Map<String, PasswordEntry> passwordStore;


    public PasswordManager(EncryptionStrategy encryptionStrategy){
        this.encryptionStrategy = encryptionStrategy;
        this.passwordStore = new HashMap<>();
    }

    public boolean deleteCredentials(String service) {
        return passwordStore.remove(service) != null;
    }

    public void addCredentials(String service, String userId, String password) {
        String encryptedPassword = encryptionStrategy.encrypt(password);
        passwordStore.put(service, new PasswordEntry(userId, encryptedPassword));
    }

    public PasswordEntry getCredentials(String service) {
        PasswordEntry entry = passwordStore.get(service);
        if (entry == null) return null;

        String decryptedPassword = encryptionStrategy.decrypt(entry.getPassword());
        return new PasswordEntry(entry.getUserId(), decryptedPassword);
    }

}