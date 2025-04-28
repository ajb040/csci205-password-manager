package org.ABAKBM;

public class Main {
    public static void main(String[] args) throws Exception {
        EncryptionManager manager = new EncryptionManager();

        // Save this key securely if you want to reuse later!
        String key = manager.getBase64Key();
        System.out.println("Key: " + key);

        // Encrypt
        String encrypted = manager.encrypt("mypassword123");
        System.out.println("Encrypted: " + encrypted);

        // Decrypt
        String decrypted = manager.decrypt(encrypted);
        System.out.println("Decrypted: " + decrypted);

        // Example of loading existing key:
        EncryptionManager manager2 = new EncryptionManager(key);
        String decryptedAgain = manager2.decrypt(encrypted);
        System.out.println("Decrypted with loaded key: " + decryptedAgain);
    }
}