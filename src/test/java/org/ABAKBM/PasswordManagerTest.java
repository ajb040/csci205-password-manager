/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/24/2025
 * Time: 10:43 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: PasswordManagerTest
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordManagerTest {

    private User user;
    private PasswordManager passwordManager;

    @BeforeEach
    void setUp() {
        user = new User("testUser", "testPass");
        passwordManager = new PasswordManager(user);
        user.login("testPass"); // Ensure user is logged in before every test
    }

    @Test
    void testAddPassword() {
        passwordManager.addPassword("example.com", "pass123");
        assertTrue(passwordManager.hasPassword("example.com"));
        assertEquals("pass123", passwordManager.getPassword("example.com"));
    }

    @Test
    void testGetPassword() {
        passwordManager.addPassword("site.com", "securePass");
        String retrievedPassword = passwordManager.getPassword("site.com");
        assertEquals("securePass", retrievedPassword);
    }

    @Test
    void testRemovePassword() {
        passwordManager.addPassword("delete.com", "deleteMe");
        passwordManager.removePassword("delete.com");
        assertFalse(passwordManager.hasPassword("delete.com"));
        assertNull(passwordManager.getPassword("delete.com"));
    }

    @Test
    void testHasPasswordWhenPresent() {
        passwordManager.addPassword("check.com", "check123");
        assertTrue(passwordManager.hasPassword("check.com"));
    }

    @Test
    void testHasPasswordWhenAbsent() {
        assertFalse(passwordManager.hasPassword("nonexistent.com"));
    }

    @Test
    void testUpdatePasswordWhenPresent() {
        passwordManager.addPassword("update.com", "oldPass");
        passwordManager.updatePassword("update.com", "newPass");
        assertEquals("newPass", passwordManager.getPassword("update.com"));
    }

    @Test
    void testUpdatePasswordWhenAbsent() {
        passwordManager.updatePassword("missing.com", "somePass");
        assertFalse(passwordManager.hasPassword("missing.com"), "Should not create new entry when updating nonexistent key");
    }

    @Test
    void testMultiplePasswordsStoredIndependently() {
        passwordManager.addPassword("site1.com", "pass1");
        passwordManager.addPassword("site2.com", "pass2");

        assertEquals("pass1", passwordManager.getPassword("site1.com"));
        assertEquals("pass2", passwordManager.getPassword("site2.com"));
    }

    @Test
    void testOverwritePassword() {
        passwordManager.addPassword("site.com", "firstPass");
        passwordManager.addPassword("site.com", "secondPass");
        assertEquals("secondPass", passwordManager.getPassword("site.com"));
    }

    @Test
    void testAccessWithoutLogin() {
        user.logout(); // Force logout
        passwordManager.addPassword("locked.com", "shouldNotAdd");
        assertNull(passwordManager.getPassword("locked.com"));
        assertFalse(passwordManager.hasPassword("locked.com"));
    }

    @Test
    void testReLoginRestoresAccess() {
        user.logout();
        assertNull(passwordManager.getPassword("site.com"));

        user.login("testPass");
        passwordManager.addPassword("relogin.com", "backAgain");
        assertEquals("backAgain", passwordManager.getPassword("relogin.com"));
    }
}
