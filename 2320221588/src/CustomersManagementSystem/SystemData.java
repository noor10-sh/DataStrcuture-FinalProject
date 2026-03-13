/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;
import java.util.ArrayList ;
public class SystemData {
    public static ArrayBag<User> users = new ArrayBag<>();
    public static CustomerQueue<Customer> waitingQueue = new CustomerQueue() ;
    public static ServedCustomerStack <Customer>ServedStack = new ServedCustomerStack();
    public static CustomerServiceTree servedTree=new CustomerServiceTree() ;
    public static int nextCustomerID = 1;
    static{
        users = new ArrayBag <User>();
        waitingQueue = new CustomerQueue();
        ServedStack = new ServedCustomerStack();
        servedTree = new CustomerServiceTree();
        users.add(new User("Hasan",123,false,true));
        users.add(new User("Kamal",111,true,true));
        users.add(new User("Noor",155,false,true));
        users.add(new User("Huda",333,false,false));
    }
    public static String generateWaitingID(){
        String id = String.format("%03d",nextCustomerID);
        nextCustomerID++;
        return id;
    }
    public static User findUser(String userName , int password){
        for(User u : users.toList()){
            if (u.userName.equalsIgnoreCase(userName)&&u.password==password) {
                return u;
            }
        }return null;
    }
    public static void displayAllUsers(){
        System.out.println("Users in system: ");
        for(User u : users.toList()){
            System.out.println("Name OF User: "+u.userName+"Are you Admin[True] oR Employee[False]: "+u.isAdmin);
            
        }
    }
    
   
}
