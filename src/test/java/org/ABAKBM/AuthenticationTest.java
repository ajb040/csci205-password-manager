/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/24/2025
 * Time: 11:23 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: AuthenticationTest
 *
 * Description:
 *
 * ****************************************
 */
package org.ABAKBM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthenticationTest {
    private AuthenticationManager authManager;
    private PasswordManager pm;
    private static final String USER1 = "bennett";
    private static final String USER2 = "andrew";
    private static final String PASS1 = "pass123";
    private static final String PASS2 = "secure456";
    private EncryptionManager encryptionManager;


    @BeforeEach
    void setUp() {
        encryptionManager = new EncryptionManager();
        authManager = new AuthenticationManager(encryptionManager);
        authManager.registerUser(USER1, PASS1);
        authManager.registerUser(USER2, PASS2);
        pm = new PasswordManager(authManager);
    }

    @Test
    void testLoginSuccess() {
        assertTrue(authManager.login(USER1, PASS1));
        assertTrue(authManager.isLoggedIn());
        assertEquals(USER1, authManager.getLoggedInUser().getUsername());
    }

    @Test
    void testLoginFailure() {
        assertFalse(authManager.login(USER2, "wrongpass"));
        assertFalse(authManager.isLoggedIn());
    }

    @Test
    void testAddPasswordWithoutLogin() {
        pm.addPassword("gmail.com", USER1, "pass123");
        assertNull(pm.getPassword("gmail.com"));
    }

    @Test
    void testAddAndRetrievePasswordAfterLogin() {
        authManager.login(USER1, PASS1);
        pm.addPassword("gmail.com", USER1, "gmailPass123");
        assertEquals("gmailPass123", pm.getPassword("gmail.com"));
    }

    @Test
    void testAccessOtherUsersPasswords() {
        // User1 adds password
        authManager.login(USER1, PASS1);
        pm.addPassword("gmail.com", USER1, "gmailPass123");
        authManager.logout();

        // User2 tries to access
        authManager.login(USER2, PASS2);
        assertNull(pm.getPassword("gmail.com"));
    }

    @Test
    void testLogoutBlocksAccess() {
        authManager.login(USER1, PASS1);
        pm.addPassword("youtube.com", USER1, "ytPass123");
        authManager.logout();
        assertNull(pm.getPassword("youtube.com"));
    }

    @Test
    void testPasswordUpdateAfterLogin() {
        authManager.login(USER1, PASS1);
        pm.addPassword("instagram.com", USER1, "insta123");
        pm.updatePassword("instagram.com", "newInsta456");
        assertEquals("newInsta456", pm.getPassword("instagram.com"));
    }

    @Test
    void testRemovePasswordAfterLogin() {
        authManager.login(USER1, PASS1);
        pm.addPassword("snapchat.com", USER1, "snap123");
        assertTrue(pm.hasPassword("snapchat.com"));

        pm.removePassword("snapchat.com");
        assertFalse(pm.hasPassword("snapchat.com"));
    }

    @Test
    void testUserIsolation() {
        // User1 creates entry
        authManager.login(USER1, PASS1);
        pm.addPassword("github.com", USER1, "ghPass123");
        authManager.logout();

        // User2 creates entry with same website
        authManager.login(USER2, PASS2);
        pm.addPassword("github.com", USER2, "ghSecure456");

        // Verify separate entries
        assertEquals("ghSecure456", pm.getPassword("github.com"));
        authManager.logout();

        // Verify user1's entry remains intact
        authManager.login(USER1, PASS1);
        assertEquals("ghPass123", pm.getPassword("github.com"));
    }
}