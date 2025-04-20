/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/20/2025
 * Time: 4:45 PM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: DeletePassword
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;
import java.util.Scanner;

public class DeletePassword {
    private final Scanner scanner;
    private final PasswordManager manager;

    public DeletePassword(PasswordManager manager) {
        this.scanner = new Scanner(System.in);
        this.manager = manager;
    }

    public void deleteCredentials(){
        System.out.println("\n    Delete Password    ");

        System.out.print("Enter Service Name to Delete: ");
        String serviceName = scanner.nextLine();

        if (manager.deleteCredentials(serviceName)) {
            System.out.println("Successfully deleted credentials for " + serviceName);
        } else {
            System.out.println("No credentials found for " + serviceName);
        }


    }

}