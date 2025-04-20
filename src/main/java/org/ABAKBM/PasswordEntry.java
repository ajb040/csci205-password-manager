/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Bennett McKeon
 * Date: 4/20/2025
 * Time: 4:32 PM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: PasswordEntry
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

public class PasswordEntry {
    private final String userId;
    private final String password;

    public PasswordEntry(String userId, String password) {
        this.userId = userId;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public String getPassword() {
        return password;
    }




}