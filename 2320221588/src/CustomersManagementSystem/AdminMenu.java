/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class AdminMenu {
    public static void showAdminMenu(String adminName){
        Scanner in = new Scanner(System.in);
        int choice ;
        do{
            System.out.println("Welcome "+ adminName +" Admin");
            System.out.println("1- View customers queue");
            System.out.println("2- Check last served customer and by whom he was served");
            System.out.println("3- View all customers issues");
            System.out.println("4- Manage employees");
            System.out.println("5- View Customer Service Tree");
            System.out.println("6- Exit");
            System.out.println("Enter your choice: ");
            choice = in.nextInt();
            switch(choice){
                case 1 :
                    viewCustomerQueue();
                    break;
                case 2 :
                    checkLastServedCustomerAndByWhom();
                    break;
                case 3 :
                    viewAllCustomerIssues();
                    break;
                case 4 :
                    mangeEmployees(in);
                    break;
                case 5 :
                    viewCustomerServiceTree(adminName);
                    break;
                case 6 :
                    System.out.println("Logging out...Goodbye , "+adminName+"!");
                    return ;
                default:
                    System.out.println("Invaild choice ,please try agin!!");
            }
            
        }while(choice!=0);
        
    }
    public static void viewCustomerQueue(){
        if (SystemData.waitingQueue==null||SystemData.waitingQueue.isEmpty()) {
            System.out.println("No customer is waiting in queue...");
            return ;
        }
        System.out.println("The are "+SystemData.waitingQueue.size()+" number waiting in list ...");
        for(Customer c : SystemData.waitingQueue.tolist()){
            System.out.println("ID: "+c.waitingID);
        }
        System.out.println("========================================");
    }
    public static void checkLastServedCustomerAndByWhom(){
         if (SystemData.ServedStack==null||SystemData.ServedStack.isEmpty()) {
            System.out.println("No customer have been served yet...");
            return ;
        }
         Customer last = SystemData.ServedStack.peek();
         System.out.println("The Last customer served is: "+last.name+", "+last.servedBy+" served him");
         System.out.println("========================================");
    }
    public static void viewAllCustomerIssues(){
        if (SystemData.ServedStack==null||SystemData.ServedStack.isEmpty()) {
            System.out.println("No customer to show...");
            return ;
        }
        System.out.println("All customers issue: ");
        for (Customer c : SystemData.ServedStack.toList()) {
            System.out.println("Name is: "+c.name);
            System.out.println("ID is: "+c.ID);
            System.out.println("Address is: "+c.address);
            System.out.println("Issue is: "+c.issue);
            System.out.println("Solved sitution: "+c.isSolved);
            System.out.println("Served By: "+c.servedBy);
        }
        System.out.println("========================================");
    }
    public static void mangeEmployees(Scanner input){
        ArrayList <User> userList = SystemData.users.toList();
        Scanner in = new Scanner(System.in);
        if (userList.isEmpty()) {
            System.out.println("No employees in the system...");
            return ;
        }
        System.out.println("Employees list: ");
        int count = 1;
        ArrayList<User> employeeOnly = new ArrayList<>();
        for(User u : userList){
            if (!u.isAdmin) {
                System.out.println("\t"+count+"-"+u.userName);
                employeeOnly.add(u);
                count++;
            }
        }
        if(employeeOnly.isEmpty()){
            System.out.println("No employee To manage!!");
            return ;
        }
        System.out.print("Enter employee number to manage (0 to cancel): ");
        int empNumber = in.nextInt();
        System.out.println(" ");
        if(empNumber <= 0 || empNumber>employeeOnly.size()){
            System.out.println("Back To Admin Menu...");
            return ;
        }
        User selected = employeeOnly.get(empNumber-1);
        System.out.println("Managing Employee: "+selected.userName);
        int subChoise;
        do{
            System.out.println(" ::Employee Managament:: ");
            System.out.println("What do you want to do with this Employee?");
            System.out.println("1- Disable/Enable user");
            System.out.println("2- Change Name");
            System.out.print("Enter your selection: ");
            subChoise = in.nextInt();
            System.out.println("");
            switch(subChoise){
                case 1 :
                    selected.isActive = !selected.isActive;
                    System.out.println("Employee "+selected.userName+" is now[yes: Active],[no: Enable]: "+selected.isActive);
                    break;
                case 2 :
                    System.out.print("Enter new name of employee: ");
                    String newName = in.next();
                    System.out.println("");
                    if(newName.trim().isEmpty()){
                        System.out.println("Wheres the name? name cant be empty..");
                    }else{
                        System.out.println("Old name is: "+selected.userName);
                        selected.userName = newName;
                        System.out.println("Name changed successfuly to: "+selected.userName);
                    }
                    break;
                default:
                    System.out.println("Invaild choise!! Try agin..");
                    return ;
            }
            
        }while(subChoise !=0);
        System.out.println("========================================");
    }
    public static void viewCustomerServiceTree(String adminName){
        if (SystemData.servedTree==null||SystemData.servedTree.getRoot()==null) {
            System.out.println("Service Tree is Empty!!");
            return ;
            
        }System.out.println("Customer service tree is: ");
        System.out.println("Active Admin is: "+adminName);
        System.out.println("Customer stored in the tree: ");
        SystemData.servedTree.displayTree(SystemData.servedTree.getRoot(), " ");
        System.out.println("Total Customer in tree: "+SystemData.servedTree.countCustomers());
        System.out.println("========================================");
    }
    
}
