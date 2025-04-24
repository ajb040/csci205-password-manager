/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/24/2025
 * Time: 10:49 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: UserTest
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private User user;
    private PasswordEntry entry1;
    private PasswordEntry entry2;

    @BeforeEach
    void setUp() {
        user = new User("bennett", "securePass123");
        user.login("securePass123");

        entry1 = new PasswordEntry("gmail.com", "bennettUser", "pass1", "http://gmail.com", "notes1", "email");
        entry2 = new PasswordEntry("yahoo.com", "benny", "pass2", "http://yahoo.com", "some note", "");
    }

    @Test
    void testStorePasswordEntryAddsToDefaultWhenNoCategory() {
        user.storePasswordEntry(entry2);
        List<PasswordEntry> defaultPasswords = user.getPasswordsByCategory("Default");
        assertTrue(defaultPasswords.contains(entry2));
    }

    @Test
    void testStorePasswordEntryCreatesAndAddsToCategory() {
        user.storePasswordEntry(entry1);
        List<PasswordEntry> categoryPasswords = user.getPasswordsByCategory("email");
        assertTrue(categoryPasswords.contains(entry1));
    }

    @Test
    void testRetrievePasswordEntry() {
        user.storePasswordEntry(entry1);
        PasswordEntry result = user.retrievePasswordEntry("gmail.com");
        assertNotNull(result);
        assertEquals(entry1, result);
    }

    @Test
    void testRetrievePasswordEntryNotFound() {
        assertNull(user.retrievePasswordEntry("nonexistent.com"));
    }

    @Test
    void testOrganizePasswordsIntoCategory() {
        user.storePasswordEntry(entry1);
        user.storePasswordEntry(entry2);
        List<PasswordEntry> entries = List.of(entry1, entry2);

        boolean success = user.organizePasswordsIntoCategory("Work", entries);
        assertTrue(success);

        List<PasswordEntry> workPasswords = user.getPasswordsByCategory("Work");
        assertTrue(workPasswords.contains(entry1));
        assertTrue(workPasswords.contains(entry2));
    }

    @Test
    void testSearchThroughStoredPasswords() {
        user.storePasswordEntry(entry1);
        user.storePasswordEntry(entry2);
        List<PasswordEntry> results = user.searchThroughStoredPasswords("bennett");

        assertTrue(results.contains(entry1));
        assertFalse(results.contains(entry2));
    }

    @Test
    void testSearchReturnsEmptyWhenNoMatches() {
        user.storePasswordEntry(entry1);
        List<PasswordEntry> results = user.searchThroughStoredPasswords("zzz");
        assertTrue(results.isEmpty());
    }

    @Test
    void testGetPasswordsByCategoryReturnsEmptyForUnknownCategory() {
        List<PasswordEntry> unknownCategory = user.getPasswordsByCategory("Unknown");
        assertTrue(unknownCategory.isEmpty());
    }

    @Test
    void testGetAllCategories() {
        user.storePasswordEntry(entry1);
        List<String> categories = user.getAllCategories();
        assertTrue(categories.contains("Default"));
        assertTrue(categories.contains("email"));
    }

    @Test
    void testGetAllPasswords() {
        user.storePasswordEntry(entry1);
        user.storePasswordEntry(entry2);
        List<PasswordEntry> all = user.getAllPasswords();
        assertTrue(all.contains(entry1));
        assertTrue(all.contains(entry2));
    }

    @Test
    void testRemovePasswordEntry() {
        user.storePasswordEntry(entry1);
        boolean removed = user.removePasswordEntry(entry1);
        assertTrue(removed);
        assertFalse(user.getAllPasswords().contains(entry1));
    }

    @Test
    void testRemovePasswordEntryNullReturnsFalse() {
        assertFalse(user.removePasswordEntry(null));
    }

    @Test
    void testGetUsername() {
        assertEquals("bennett", user.getUsername());
    }

    @Test
    void testSetUsername() {
        user.setUsername("newName");
        assertEquals("newName", user.getUsername());
    }

    @Test
    void testVerifyMasterPasswordCorrect() {
        assertTrue(user.verifyMasterPassword("securePass123"));
    }

    @Test
    void testVerifyMasterPasswordIncorrect() {
        assertFalse(user.verifyMasterPassword("wrongPass"));
    }

    @Test
    void testSetMasterPasswordSuccess() {
        user.setMasterPassword("securePass123", "newPass456");
        assertTrue(user.verifyMasterPassword("newPass456"));
    }

    @Test
    void testSetMasterPasswordFailsWithWrongCurrentPassword() {
        user.setMasterPassword("wrongPass", "newPass456");
        assertFalse(user.verifyMasterPassword("newPass456"));
    }

    @Test
    void testLoginLogoutFlow() {
        user.logout();
        assertFalse(user.isLoggedIn());

        assertTrue(user.login("securePass123"));
        assertTrue(user.isLoggedIn());

        user.logout();
        assertFalse(user.isLoggedIn());
    }

    @Test
    void testStoreAndRetrieveWhileLoggedOut() {
        user.logout();
        assertFalse(user.storePasswordEntry(entry1));
        assertNull(user.retrievePasswordEntry("gmail.com"));
        assertNull(user.getAllPasswords());
    }
}
