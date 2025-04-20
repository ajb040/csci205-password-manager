package org.ABAKBM;

public class Main {
    public static void main(String[] args) {
        EncryptionStrategy strategy = new CurrentEncryption();
        PasswordManager manager = new PasswordManager(strategy);


        AddPassword passwordAdder = new AddPassword(manager);

        passwordAdder.addNewCredentials();




    }
}