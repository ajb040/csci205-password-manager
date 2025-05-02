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
    private AuthenticationManager authManager;
    private PasswordManager passwordManager;
    private static final String TEST_USER = "testUser";
    private static final String TEST_PASS = "testPass";
    private EncryptionManager encryptionManager;

    @BeforeEach
    void setUp() {
        encryptionManager = new EncryptionManager();
        authManager = new AuthenticationManager(encryptionManager);
        authManager.registerUser(TEST_USER, TEST_PASS);
        authManager.login(TEST_USER, TEST_PASS);
        passwordManager = new PasswordManager(authManager);
    }

    @Test
    void testAddPassword() {
        passwordManager.addPassword("example.com", TEST_USER, "pass123");
        assertTrue(passwordManager.hasPassword("example.com"));
        assertEquals("pass123", passwordManager.getPassword("example.com"));
    }

    @Test
    void testGetPassword() {
        passwordManager.addPassword("site.com", TEST_USER, "securePass");
        String retrievedPassword = passwordManager.getPassword("site.com");
        assertEquals("securePass", retrievedPassword);
    }

    @Test
    void testRemovePassword() {
        passwordManager.addPassword("delete.com", TEST_USER, "deleteMe");
        passwordManager.removePassword("delete.com");
        assertFalse(passwordManager.hasPassword("delete.com"));
        assertNull(passwordManager.getPassword("delete.com"));
    }

    @Test
    void testHasPasswordWhenPresent() {
        passwordManager.addPassword("check.com", TEST_USER, "check123");
        assertTrue(passwordManager.hasPassword("check.com"));
    }

    @Test
    void testHasPasswordWhenAbsent() {
        assertFalse(passwordManager.hasPassword("nonexistent.com"));
    }

    @Test
    void testUpdatePasswordWhenPresent() {
        passwordManager.addPassword("update.com", TEST_USER, "oldPass");
        passwordManager.updatePassword("update.com", "newPass");
        assertEquals("newPass", passwordManager.getPassword("update.com"));
    }

    @Test
    void testUpdatePasswordWhenAbsent() {
        passwordManager.updatePassword("missing.com", "somePass");
        assertFalse(passwordManager.hasPassword("missing.com"),
                "Should not create new entry when updating nonexistent key");
    }

    @Test
    void testMultiplePasswordsStoredIndependently() {
        passwordManager.addPassword("site1.com", TEST_USER, "pass1");
        passwordManager.addPassword("site2.com", TEST_USER, "pass2");

        assertEquals("pass1", passwordManager.getPassword("site1.com"));
        assertEquals("pass2", passwordManager.getPassword("site2.com"));
    }

    @Test
    void testOverwritePassword() {
        passwordManager.addPassword("site.com", TEST_USER, "firstPass");
        passwordManager.updatePassword("site.com", "secondPass");
        assertEquals("secondPass", passwordManager.getPassword("site.com"));
    }

    @Test
    void testAccessWithoutLogin() {
        authManager.logout();
        passwordManager.addPassword("locked.com", TEST_USER, "shouldNotAdd");
        assertNull(passwordManager.getPassword("locked.com"));
        assertFalse(passwordManager.hasPassword("locked.com"));
    }

    @Test
    void testReLoginRestoresAccess() {
        authManager.logout();
        assertNull(passwordManager.getPassword("site.com"));

        authManager.login(TEST_USER, TEST_PASS);
        passwordManager.addPassword("relogin.com", TEST_USER, "backAgain");
        assertEquals("backAgain", passwordManager.getPassword("relogin.com"));
    }

    @Test
    void testUserSpecificStorage() {
        // Add password for test user
        passwordManager.addPassword("shared.com", TEST_USER, "user1Pass");

        // Create second user
        authManager.registerUser("anotherUser", "diffPass");
        authManager.logout();

        // Login as second user
        authManager.login("anotherUser", "diffPass");
        passwordManager.addPassword("shared.com", "anotherUser", "user2Pass");

        // Verify separate storage
        assertEquals("user2Pass", passwordManager.getPassword("shared.com"));

        // Switch back to original user
        authManager.logout();
        authManager.login(TEST_USER, TEST_PASS);
        assertEquals("user1Pass", passwordManager.getPassword("shared.com"));
    }
}