/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

import java.util.Scanner;

public class EmployeeMenu {

    public static void showEmployeeMenu(String empName) {
        Scanner in = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Welcome " + empName + " Employee");
            System.out.println("1- Serve the next customer");
            System.out.println("2- Check last served customer");
            System.out.println("3- View all served customers");
            System.out.println("4- View a served customer issue by ID");
            System.out.println("5-logout!!");
            System.out.print("Please Enter Your Choice : ");
            choice = in.nextInt();
            switch (choice) {
                case 1:
                    serveNextCustomer(empName);
                    break;
                case 2:
                    checkLastServedCustomer(empName);
                    break;
                case 3:
                    viewAllServedCustomers(empName);
                    break;
                case 4:
                    viewCustomerByIdOrName(empName);
                    break;
                case 5:
                    System.out.println("Logging out...Goodbye , " + empName + "!");
                    return ;
                default:
                    System.out.println("Invaild choice ,please try agin!!");
            }

        } while (choice != 0);

    }

    public static void serveNextCustomer(String empName) {
        Scanner in = new Scanner(System.in);
        if (SystemData.waitingQueue.isEmpty()) {
            System.out.println("No customers is waiting in Queue!");
            return;

        }
        Customer current = SystemData.waitingQueue.dequeue();
        current.servedBy=empName;
        System.out.println("Serving Customer: " + current.waitingID);
        System.out.println("Enter customer name: ");
        current.name = in.next();
        System.out.println("Enter customer ID number: ");
        current.ID = in.next();
        System.out.println("Enter customer address: ");
        current.address = in.next();
        System.out.println("Enter customer isuue: ");
        current.issue = in.next();
        
        System.out.println("Enter customer issue solved or not: ");
        int solved = in.nextInt();
        current.isSolved = (solved == 1);
        SystemData.ServedStack.push(current);
        SystemData.servedTree.insert(current);
        System.out.println("Customer served successfuly");
        System.out.println("========================================");
    }

    public static void checkLastServedCustomer(String empName) {
        if (SystemData.ServedStack.isEmpty()) {
            System.out.println("No customer is served yet!!");
            return;
        }
        Customer last = (Customer) SystemData.ServedStack.peek();
        System.out.println("You served " + last.name + " and his ID number: " + last.waitingID);
        System.out.println(last.name);
        System.out.println(last.ID);
        System.out.println(last.address);
        System.out.println(last.issue);
        System.out.println("Does customer issue solved?[1:solved ,0:notSolved]: " + last.isSolved);
        System.out.println("========================================");
    }

    public static void viewAllServedCustomers(String empName) {
        if (SystemData.ServedStack.isEmpty()) {
            System.out.println("No served customer To Show!!");
            return;
        }
        System.out.println("The number of served customer is= "+SystemData.ServedStack.size());
        System.out.println("Served customers are: ");
        for(Customer c : SystemData.ServedStack.toList()){
        System.out.println("Name: "+c.name);
        System.out.println("National ID: "+c.ID);
        System.out.println("Address: "+c.address);
        System.out.println("Issue Description: "+c.issue);
        System.out.println("Does customer issue solved?[1:solved ,0:notSolved]: " + c.isSolved);
        }System.out.println("===================================================");
            

    }

    public static void viewCustomerByIdOrName(String empName) {
        Scanner in = new Scanner(System.in);

        if (SystemData.ServedStack.isEmpty()) {
            System.out.println("No served customer To Search!!");
            return;
        }
        System.out.print("Enter customer ID or Name: ");
        String searchValue = in.nextLine();
        boolean found = false;
        for (Customer c :  SystemData.ServedStack.toList()) {
            if (c.waitingID.equalsIgnoreCase(searchValue) || c.name.equalsIgnoreCase(searchValue)) {
                System.out.println("\n Customer Found ^_^");
                System.out.println("The name is: " + c.name);
                System.out.println("The ID is: " + c.ID);
                System.out.println("The address is: " + c.address);
                System.out.println("The issue is: " + c.issue);
                System.out.println("Solved of issue: " + c.isSolved);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Customer not Found!!");
        }
        System.out.println("========================================");
    }
}
