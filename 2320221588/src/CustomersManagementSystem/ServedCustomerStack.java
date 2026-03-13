/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

import java.util.ArrayList;


public class ServedCustomerStack<T> {
      class Node<T> {

        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }

    }
    Node<T> top;
    int size;

    public ServedCustomerStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        Node<T> newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public T pop() {
        if (top == null) {
            System.out.println("Stack is Empty!!");
            return null;
        } else {
            T data = top.data;
            top = top.next;
            size--;
            return data;
        }

    }

    public T peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }
 
    public void display(){
        if (isEmpty()) {
            System.out.println("Stack is Empty!!");
            return ;
            
        }Node <T> current = top;
        while(current!=null){
            System.out.println(current.data);
            current = current.next;
        }

    }
    public ArrayList<T> toList(){
        ArrayList <T> list = new ArrayList<>();
        Node <T> current = top;
        while(current!=null){
            list.add(current.data);
            current = current.next;
        }
        return list;
    }
    public int size(){
        int count = 0;
        Node <T> current = top;
        while(current!=null){
            count++;
            current = current.next;
        }
        return count;
    }
}
