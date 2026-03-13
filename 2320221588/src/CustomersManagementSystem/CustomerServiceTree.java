/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

class CustomerServiceTree<T> {

    public class Node<T> {

        public T data;
        public Node<T> left;
        public Node<T> right;

        public Node(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public Node<Customer> root;

    public CustomerServiceTree() {
        this.root = null;
    }

    public void insert(Customer customer) {
        root = insertRec(root, customer);
    }

    private Node<Customer> insertRec(Node<Customer> current, Customer customer) {
        if (current == null) {
            return new Node<>(customer);
        }
        if (customer.waitingID.compareTo(current.data.waitingID) < 0) {
            current.left = insertRec(current.left, customer);
        } else if (customer.waitingID.compareTo(current.data.waitingID) > 0) {
            current.right = insertRec(current.right, customer);
        } else {
            System.out.println("Customer with ID= " + customer.waitingID + " aleary exit in the tree");
        }
        return current;
    }

    public Customer search(String id) {
        return searchRec(root, id);
    }

    private Customer searchRec(Node<Customer> current, String id) {
        if (current == null) {
            return null;
        }
        if (id.equalsIgnoreCase(current.data.waitingID)) {
            return current.data;
        } else if (id.compareTo(current.data.waitingID) < 0) {
            return searchRec(current.left, id);
        } else {
            return searchRec(current.right, id);
        }
    }

    public void displayTree(Node<Customer> node, String prefix) {
        if(node==null)
            return ;
        displayTree(node.left," ");
        Customer c = node.data;
        System.out.println("Employee name: "+c.servedBy);
        System.out.println("\tName: "+c.name +" ,Issue: "+c.issue+",His problem is Solved or not: "+c.isSolved);
        displayTree(node.right," ");

    }
    public Node<Customer> getRoot(){
        return this.root;
    }
    public int countCustomers(){
        return countRec(root);
    }
    private int countRec(Node <Customer> node ){
        if (node == null) {
            return 0 ;
        }
        return 1+countRec(node.left)+countRec(node.right);
    }
    public void delete(String id){
        root = deleteRec(root , id);
    }
    private Node<Customer> deleteRec(Node <Customer> current , String id){
        if(current == null)
            return null;
        if(id.compareTo(current.data.waitingID)<0)
            current.left= deleteRec(current.left,id);
        else if(id.compareTo(current.data.waitingID)>0)
            current.right= deleteRec(current.right,id);
        else{
            if(current.left==null)
                return current.right;
            if(current.right==null)
                return current.left;
            Node <Customer> smallest = findMin(current.right);
            current.data = smallest.data;
            current.right = deleteRec(current.right,smallest.data.waitingID);
        }
        return current;
    }
    private Node <Customer> findMin(Node <Customer> node){
        while(node.left!= null){
            node = node.left;
        }
        return node;
    }
}
