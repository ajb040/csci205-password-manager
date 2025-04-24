/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 * Name: Aiden Kim, Bennett McKeon
 * Date: 4/20/2025
 * Time: 3:33 PM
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
    private final AuthenticationManager authManager;
    private final Map<String, PasswordEntry> temporaryCache;

    public PasswordManager(AuthenticationManager authManager) {
        this.authManager = authManager;
        this.temporaryCache = new HashMap<>();
    }

    public void addPassword(String website, String username, String encryptedPassword) {
        if (!authManager.isLoggedIn()) {
            return;
        }

        User currentUser = authManager.getLoggedInUser();
        PasswordEntry entry = new PasswordEntry(website, username, encryptedPassword);
        currentUser.storePasswordEntry(entry);
        temporaryCache.put(website, entry);
    }

    public String getPassword(String website) {
        if (!authManager.isLoggedIn()) {
            return null;
        }

        User currentUser = authManager.getLoggedInUser();
        PasswordEntry entry = currentUser.retrievePasswordEntry(website);

        if (entry != null) {
            return entry.getEncryptedPassword();
        }
        return null;
    }

    public boolean removePassword(String website) {
        if (!authManager.isLoggedIn()) {
            return false;
        }

        User currentUser = authManager.getLoggedInUser();
        PasswordEntry entry = currentUser.retrievePasswordEntry(website);

        if (entry == null) {
            return false;
        }
        return currentUser.removePasswordEntry(entry);
    }

    public boolean hasPassword(String website) {
        if (!authManager.isLoggedIn()) {
            return false;
        }

        User currentUser = authManager.getLoggedInUser();
        PasswordEntry entry = currentUser.retrievePasswordEntry(website);
        return entry != null;
    }

    public void updatePassword(String website, String newEncryptedPassword) {
        if (!authManager.isLoggedIn()) {
            return;
        }

        User currentUser = authManager.getLoggedInUser();
        PasswordEntry entry = currentUser.retrievePasswordEntry(website);

        if (entry != null) {
            entry.updatePassword(newEncryptedPassword);
        }
    }

    public void clearCache() {
        temporaryCache.clear();
    }
}