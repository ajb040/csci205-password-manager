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

import

import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private String masterPassword;
    private List<PasswordEntry> passwordEntries;
    private List<String> categories;

    public User(String username, String masterPassword) {
        this.username = username;
        this.masterPassword = masterPassword;
        this.passwordEntries = new ArrayList<>();
        this.categories = new ArrayList<>();

        public void addPasswordEntry(PasswordEntry entry) {
            //Store and also get password entries
        }

        public void removePasswordEntry(PasswordEntry entry) {
            //remove any entry
        }

        public List<PasswordEntry> getPasswordEntries() {
            return passwordEntries;
        }

        public void organizeByCategory(String category) {
            //Organize passwords into different categories
        }

        public List<PasswordEntry> searchPasswords(String query) {
            //search through stored passwords
            return null;
        }
    }
}