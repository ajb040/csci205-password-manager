/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Aiden Kim
 * Date: 4/20/25
 * Time: 1:55 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: ActivityLogger
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import java.util.ArrayList;
import java.util.List;

public class ActivityLogger {
    private List<String> activityLog;

    public ActivityLogger() {
        this.activityLog = new ArrayList<>();
    }

    public void logAuthenticationAttempt(String username, boolean success) {
        //Log authentication attempts
    }

    public void recordEntryChange(PasswordEntry Entry, String changeType) {
        //record changes to entries
    }

    public String generateActivityReport() {
        //make actiivty report
        return null;
    }
}