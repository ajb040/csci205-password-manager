/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Aiden Kim
 * Date: 4/20/25
 * Time: 1:41 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: User
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class User {
    private String username;
    private String masterPassword;
    private Map<String, List<PasswordEntry>> categories;
    private List<PasswordEntry> allPasswords;
    private boolean loggedIn = false;

    /**
     * Constructor to create a new user with a username and master password
     *
     * @param username
     * @param masterPassword
     */
    public User(String username, String masterPassword) {
        this.username = username;
        this.masterPassword = masterPassword;
        this.categories = new HashMap<>();
        this.allPasswords = new ArrayList<>();

        //Create a default category for uncategorized passwords
        categories.put("Default", new ArrayList<>());
    }

    public boolean login(String password) {
        if (verifyMasterPassword(password)) {
            loggedIn = true;
            return true;
        }
        return false;
    }

    public void logout() {
        loggedIn = false;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    /**
     * Store a new password entry
     *
     * @param entry The password entry to store
     * @return true if successful
     */
    public boolean storePasswordEntry(PasswordEntry entry) {
        if(!loggedIn || entry == null) {
            return false;
        }

        allPasswords.add(entry);

        //Add to default category if no category is specified
        String category = entry.getCategory();
        if (category == null || category.isEmpty()) {
            categories.get("Default").add(entry);
        } else {
            //Create category if it doesn't exist
            if (!categories.containsKey(category)) {
                categories.put(category, new ArrayList<>());
            }
            categories.get(category).add(entry);
        }
        return true;
    }

    /**
     * Retrieve a password entry by website/app name
     *
     * @param websiteOrApp The website or app name
     * @return The password entry if found, null otherwise
     */
    public PasswordEntry retrievePasswordEntry(String websiteOrApp) {
        if (!loggedIn){
            return null;
        }
        for (PasswordEntry entry: allPasswords) {
            if (entry.getWebsiteOrApp().equals(websiteOrApp)) {
                return entry;
            }
        }

        return null;
    }

    public boolean organizePasswordsIntoCategory(String category, List<PasswordEntry> entries) {
        if (!loggedIn){
            return false;
        }
        if (category == null || category.isEmpty() || entries == null) {
            return false;
        }

        if (!categories.containsKey(category)) {
            categories.put(category, new ArrayList<>());
        }

        //Add entries to category
        for (PasswordEntry entry: entries) {
            if (!categories.get(category). contains(entry)) {
                categories.get(category).add(entry);
                entry.setCategory(category);
            }
        }

        return true;
    }

    public List<PasswordEntry> searchThroughStoredPasswords(String keyword) {
        if (!loggedIn){
            return null;
        }
        List<PasswordEntry> results = new ArrayList<>();

        if (keyword == null || keyword.isEmpty()) {
            return results;
        }

        for (PasswordEntry entry : allPasswords) {
            if (entry.getWebsiteOrApp().contains(keyword) ||
            entry.getUsername().contains(keyword) ||
            entry.getNotes().contains(keyword)) {
                results.add(entry);
            }
        }

        return results;
    }

    public List<PasswordEntry> getPasswordsByCategory(String category) {
        if (!loggedIn){
            return null;
        }
        if (categories.containsKey(category)) {
            return new ArrayList<>(categories.get(category));
        }
        return new ArrayList<>();
    }

    public List<String> getAllCategories() {
        return new ArrayList<>(categories.keySet());
    }

    public List<PasswordEntry> getAllPasswords() {
        if(!loggedIn) {
            return null;
        }
        return new ArrayList<>(allPasswords);
    }

    public boolean removePasswordEntry(PasswordEntry entry) {
        if (!loggedIn || entry == null) {
            return false;
        }

        for (List<PasswordEntry> categoryEntries : categories.values()) {
            categoryEntries.remove(entry);
        }

        return allPasswords.remove(entry);
    }

    public String getUsername() {
        if (!loggedIn) {
            return null;
        }
        return username;
    }

    public void setUsername(String username) {
        if (!loggedIn) {
            return;
        }
        this.username = username;
    }

    public boolean verifyMasterPassword(String password) {
        return masterPassword.equals(password);
    }

    public void setMasterPassword(String currentPassword, String newPassword) {
        if (verifyMasterPassword(currentPassword)) {
            this.masterPassword = newPassword;
        }
    }
}