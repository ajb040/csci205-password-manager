package org.ABAKBM;

public class Main {
    public static void main(String[] args) {
        EncryptionStrategy strategy = new CurrentEncryption();

        PasswordManager manager = new PasswordManager(strategy);

        manager.addPassword("user1", "password123");

        String password = manager.getPassword("user1");
        System.out.println(password);


    }
}