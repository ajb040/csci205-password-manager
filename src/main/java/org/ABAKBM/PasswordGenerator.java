/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Aiden Kim
 * Date: 4/20/25
 * Time: 1:48 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: PasswordGenerator
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

public class PasswordGenerator {
    private int length;
    private boolean includeUppercase;
    private boolean includeLowercase;
    private boolean includeNumbers;
    private boolean includeSpecialChars;

    public PasswordGenerator() {
        this.length = 12;
        this.includeUppercase = true;
        this.includeLowercase = true;
        this.includeNumbers = true;
        this.includeSpecialChars = true;
    }

    public String generatePassword() {
        return null;
    }

    public void setPasswordComplexity(int length, boolean upper, boolean lower, boolean numbers, boolean special) {
        //Customize password complexity
    }

    public int evaluatePasswordStrength(String password) {
        return 0;
    }

    public String copyPassword() {
        //copy password feature
        return null;
    }
}
