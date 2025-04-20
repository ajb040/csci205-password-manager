/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/20/2025
 * Time: 4:21 PM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: AddPassword
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import java.util.Scanner;

public class AddPassword {
    private final Scanner scanner;
    private final PasswordManager manager;

    public AddPassword(PasswordManager manager) {
        this.scanner = new Scanner(System.in);
        this.manager = manager;
    }

    public void addNewCredentials() {
        System.out.println("\n    Add New Password     ");

        System.out.print("Enter service name (e.g., Disney, Bank): ");
        String service = scanner.nextLine();

        System.out.print("Enter user ID: ");
        String userId = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        manager.addCredentials(service, userId, password);
        System.out.println("Credentials added successfully for " + service);
    }
}