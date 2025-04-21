/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Spring 2025
 *
 * Name: Aiden Kim
 * Date: 4/20/25
 * Time: 1:50 AM
 *
 * Project: csci205_final
 * Package: org.ABAKBM
 * Class: CategoryManager
 *
 * Description:
 *
 * ****************************************
 */

package org.ABAKBM;

import java.util.ArrayList;
import java.util.List;

public class CategoryManager {
    private List<String> categories;

    public CategoryManager() {
        this.categories = new ArrayList<>();
        categories.add("Social");
        categories.add("Work");
        categories.add("Finance");
        categories.add("Education");
        categories.add("Shopping");
        categories.add("Other");
    }

    public void createCategory(String category) {
        //Create password categories
    }

    public void assignPasswordToCategory(PasswordEntry entry, String category) {
        //Assign the password to a category
    }

    public void renameCategory(String oldName, String newName) {
        //Rename categories
    }

    public void deleteCategory(String category) {
        //delete categories
    }

    public List<String> getCategories() {
        return categories;
    }
}