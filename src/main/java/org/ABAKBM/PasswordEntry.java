/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Aiden Kim
 * Date: 4/20/25
 * Time: 1:44 AM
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

import java.util.Date;

public class PasswordEntry {
    private String website;
    private String username;
    private String encryptedPassword;
    private String url;
    private String notes;
    private Date creationDate;
    private Date modificationDate;
    private String category;

    public PasswordEntry(String website, String username, String password, String url, String notes) {
        this.website = website;
        this.username = username;
        this.url = url;
        this.notes = notes;
        this.creationDate = new Date();
        this.modificationDate = new Date();

        public void setEncryptedPassword(String encryptedPassword) {
            this.encryptedPassword = encryptedPassword;
        }

        public String getWebsite() {
            return website;
        }

        public String getUsername() {
            return username;
        }

        public String getEncryptedPassword() {
            return encryptedPassword;
        }

        public void updateEntry(String website, String username, String password, String url, String notes) {
            this.modificationDate - new Date();
        }
    }
}