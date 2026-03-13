/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

import java.util.Scanner;

public class SystemMain {

    static int nextCustomerID = 1;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int choise;
        do {
            System.out.println("Welcome To Our Company \n \t <<<<Contact Company>>>>");
            System.out.println("1- Are you Customer?");
            System.out.println("2- Are you Login as Employee?");
            System.out.println("3- Are you Login as Admin?");
            System.out.println("4-Exit");
            System.out.print("Enter your Choise: ");
            choise = in.nextInt();
            System.out.println("");
            switch (choise) {
                case 1:
                    System.out.println("Press Enter to get your waiting ID: ");
                    System.out.print("<<<");
                    String userInput = in.nextLine();
                    if (userInput.trim().isEmpty()) {
                        String wiatingID = SystemData.generateWaitingID();
                        Customer newCustomer = new Customer(wiatingID);
                        SystemData.waitingQueue.enqueue(newCustomer);
                        System.out.println("Your waiting ID is: " + wiatingID);
                    }
                    System.out.println("========================================");
                    break;
                case 2:
                    System.out.print("Enter employee userName: ");
                    String empUser = in.next();
                    System.out.println(" ");
                    System.out.println("Hi " + empUser + ", now enter your password: ");
                    int password = in.nextInt();
                    User loggedUser = SystemData.findUser(empUser, password);
                    if (loggedUser == null )
                        System.out.println("No user!!");
                    else if(loggedUser.isAdmin)
                        System.out.println("This operation is for Admin not Employee");
                    else
                        EmployeeMenu.showEmployeeMenu(empUser);
                    break;
                case 3:
                    System.out.print("Enter Admin userName: ");
                    String adminUser = in.next();
                    System.out.println(" ");
                    System.out.println("Hi " + adminUser + ", now enter your password: ");
                    int adminPass = in.nextInt();
                    User admin = SystemData.findUser(adminUser, adminPass);
                     if (admin == null )
                        System.out.println("No user!!");
                    else if(!admin.isAdmin)
                        System.out.println("This operation is for Employee not Admin");
                    else
                        AdminMenu.showAdminMenu(adminUser);
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invaild choise , try agin!!");
                    break;

            }
        } while (choise != 0);
    }
}
