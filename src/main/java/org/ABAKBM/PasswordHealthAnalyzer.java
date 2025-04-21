/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Aiden Kim
 * Date: 4/20/25
 * Time: 1:53 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: PasswordHealthAnalyzer
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import java.util.List;
import java.util.Map;

public class PasswordHealthAnalyzer {
    private List<PasswordEntry> passwordEntries;

    public PasswordHealthAnalyzer(List<PasswordEntry> passwordEntries) {
        this.passwordEntries = passwordEntries;
    }

    public List<PasswordEntry> identifyWeakPasswords() {
        //find weak passwords
        return null;
    }

    public List<PasswordEntry> detectDuplicatePasswords() {
        //find duplicates
        return null;
    }

    public Map<PasswordEntry, Integer> trackPasswordAge() {
        //track password age
        return null;
    }

    public String generateHealthReport() {
        return null;
    }
}