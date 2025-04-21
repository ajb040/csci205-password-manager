/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/20/2025
 * Time: 4:07 PM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: CurrentEncryption
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

public class CurrentEncryption implements EncryptionStrategy {
    @Override
    public String encrypt(String data) {
        return data; // No encryption currently
    }

    @Override
    public String decrypt(String encryptedData) {
        return encryptedData; // No decryption needed right now
    }
}