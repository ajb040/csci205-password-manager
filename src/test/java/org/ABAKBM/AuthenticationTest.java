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

    private User user1;
    private User user2;
    private PasswordManager pm1;
    private PasswordManager pm2;

    @BeforeEach
    void setUp() {
        user1 = new User("bennett", "pass123");
        user2 = new User("andrew", "secure456");
        pm1 = new PasswordManager(user1);
        pm2 = new PasswordManager(user2);
    }

    @Test
    void testLoginSuccess() {
        assertTrue(user1.login("pass123"));
        assertTrue(user1.isLoggedIn());
    }

    @Test
    void testLoginFailure() {
        assertFalse(user2.login("wrongpass"));
        assertFalse(user2.isLoggedIn());
    }

    @Test
    void testAddPasswordWithoutLogin() {
        pm1.addPassword("gmail.com", "pass123");
        assertNull(pm1.getPassword("gmail.com"));
    }

    @Test
    void testAddAndRetrievePasswordAfterLogin() {
        user1.login("pass123");
        pm1.addPassword("gmail.com", "gmailPass123");
        assertEquals("gmailPass123", pm1.getPassword("gmail.com"));
    }

    @Test
    void testAccessOtherUsersPasswords() {
        user1.login("pass123");
        pm1.addPassword("gmail.com", "gmailPass123");

        user2.login("secure456");
        assertNull(pm2.getPassword("gmail.com")); // pm2 is user2's manager
    }

    @Test
    void testLogoutBlocksAccess() {
        user1.login("pass123");
        pm1.addPassword("youtube.com", "ytPass123");

        user1.logout();
        assertNull(pm1.getPassword("youtube.com"));
    }

    @Test
    void testPasswordUpdateAfterLogin() {
        user1.login("pass123");
        pm1.addPassword("instagram.com", "insta123");
        pm1.updatePassword("instagram.com", "newInsta456");
        assertEquals("newInsta456", pm1.getPassword("instagram.com"));
    }

    @Test
    void testRemovePasswordAfterLogin() {
        user1.login("pass123");
        pm1.addPassword("snapchat.com", "snap123");
        assertTrue(pm1.hasPassword("snapchat.com"));

        pm1.removePassword("snapchat.com");
        assertFalse(pm1.hasPassword("snapchat.com"));
    }
}
