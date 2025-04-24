/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/24/2025
 * Time: 11:01 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: AuthenticationManager
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import java.util.HashMap;
import java.util.Map;

/**
 * A class to manage user authentication: login, logout, and session control.
 */
public class AuthenticationManager {

    private final Map<String, User> userDatabase;
    private User loggedInUser = null;

    public AuthenticationManager() {
        userDatabase = new HashMap<>();
    }

    /**
     * Register a new user into the system.
     * @param username username for the new user
     * @param masterPassword password for the new user
     * @return true if registered successfully, false if username already exists
     */
    public boolean registerUser(String username, String masterPassword) {
        if (userDatabase.containsKey(username)) {
            return false; // user already exists
        }
        userDatabase.put(username, new User(username, masterPassword));
        return true;
    }

    /**
     * Attempt to login a user with their credentials.
     * @param username input username
     * @param password input password
     * @return true if login is successful
     */
    public boolean login(String username, String password) {
        User user = userDatabase.get(username);
        if (user != null && user.verifyMasterPassword(password)) {
            loggedInUser = user;
            return true;
        }
        return false;
    }

    /**
     * Log out the current user.
     */
    public void logout() {

        loggedInUser = null;
    }

    /**
     * Check if a user is currently logged in.
     * @return true if a user is logged in
     */
    public boolean isLoggedIn() {

        return loggedInUser != null;
    }

    /**
     * Get the currently logged-in user.
     * @return User object or null if not logged in
     */
    public User getLoggedInUser() {

        return loggedInUser;
    }
}
