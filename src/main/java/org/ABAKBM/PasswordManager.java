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

/**
 * PasswordManager class to manage password entries for a user.
 * It allows adding, retrieving, updating, and removing password entries.
 */
public class PasswordManager {
    private final AuthenticationManager authManager;
    private final Map<String, PasswordEntry> temporaryCache;

    /**
     * Constructor for PasswordManager.
     * @param authManager the AuthenticationManager instance to check user login status
     */
    public PasswordManager(AuthenticationManager authManager) {
        this.authManager = authManager;
        this.temporaryCache = new HashMap<>();
    }

    /**
     * Adds a password entry for the logged-in user.
     * @param website the website or application name
     * @param username the username associated with the password
     * @param encryptedPassword the encrypted password
     */
    public void addPassword(String website, String username, String encryptedPassword) {
        if (!authManager.isLoggedIn()) {
            return;
        }

        User currentUser = authManager.getLoggedInUser();
        PasswordEntry entry = new PasswordEntry(website, username, encryptedPassword);
        currentUser.storePasswordEntry(entry);
        temporaryCache.put(website, entry);
    }

    /**
     * Retrieves the password entry for a specific website or application.
     * @param website the website or application name
     * @return the encrypted password if found, null otherwise
     */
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

    /**
     * Removes a password entry for the logged-in user.
     * @param website the website or application name
     * @return true if the entry was removed successfully, false otherwise
     */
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

    /**
     * Checks if a password entry exists for the specified website or application.
     * @param website the website or application name
     * @return true if the entry exists, false otherwise
     */
    public boolean hasPassword(String website) {
        if (!authManager.isLoggedIn()) {
            return false;
        }

        User currentUser = authManager.getLoggedInUser();
        PasswordEntry entry = currentUser.retrievePasswordEntry(website);
        return entry != null;
    }

    /**
     * Updates the password entry for a specific website or application.
     * @param website the website or application name
     * @param newEncryptedPassword the new encrypted password
     */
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

    /**
     * Clears the temporary cache of password entries.
     */
    public void clearCache() {
        temporaryCache.clear();
    }
}