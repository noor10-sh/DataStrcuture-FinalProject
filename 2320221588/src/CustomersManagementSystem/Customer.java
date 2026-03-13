/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CustomersManagementSystem;

public class Customer{
    public String waitingID;
    public String name;
    public String ID;
    public String address;
    public String issue;
    public boolean isSolved;
    public String servedBy;

    public Customer(String waitingID) {
        this.waitingID = waitingID;
        this.isSolved =false;
        this.name =" ";
        this.ID =" ";
        this.address = " ";
        this.issue=" ";
        this.servedBy = "None";
    }
    public String toString(){
        return "Customer ID: "+waitingID;
    }


}
