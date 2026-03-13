/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

public class User {
    public String userName;
    public int password;
    public  boolean isAdmin;
    public boolean isActive;

    public User(String userName, int password, boolean isAdmin, boolean isActive) {
        this.userName = userName;
        this.password = password;
        this.isAdmin = isAdmin;
        this.isActive = isActive;
    }
    public String toString(){
        return userName + isAdmin + isActive;
    }
}
