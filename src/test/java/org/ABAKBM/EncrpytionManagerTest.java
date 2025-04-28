/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Andrew Bond
 * Date: 4/28/2025
 * Time: 1:53 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: EncrpytionManagerTest
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EncrpytionManagerTest {
    private EncryptionManager encryptionManager;

    @BeforeEach
    void setUp() {
        encryptionManager = new EncryptionManager();
    }

    @Test
    void testEncryptDecrypt() {
        String originalPassword = "mySecretPassword";
        String encryptedPassword = encryptionManager.encrypt(originalPassword);
        String decryptedPassword = encryptionManager.decrypt(encryptedPassword);

        assertNotEquals(originalPassword, encryptedPassword);
        assertEquals(originalPassword, decryptedPassword);
    }

    @Test
    void testEncryptNull() {
        String encrypted = encryptionManager.encrypt(null);
        assertNull(encrypted);
    }

    @Test
    void testDecryptNull() {
        String decrypted = encryptionManager.decrypt(null);
        assertNull(decrypted);
    }

}
