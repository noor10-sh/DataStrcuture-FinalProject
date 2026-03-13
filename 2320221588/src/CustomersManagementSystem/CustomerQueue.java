/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

import java.util.ArrayList;

public class CustomerQueue<T> {
        class Node<T> {

        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }

    }
    Node<T> front;
    Node<T> rear;
    int size;

    public CustomerQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T element) {
        Node<T> newNode = new Node(element);
        if (isEmpty()) { // No elements in Queue
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        System.out.println("The Value of queue is : " + element);
    }

    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T data = front.data;
        front = front.next;
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return front.data;
    }

    public boolean isEmpty() {
        if (size == 0) {
            return true;
        }
        return false;
    }

    public int size() {
       int count = 0;
       Node<T> current = front;
       if(current == null)
           return 0 ;
       while(current!=null){
           count++;
           current = current.next;
       }
        return count;   
    }
  
    public ArrayList<T> tolist() {
        ArrayList <T> list = new ArrayList<>();
        Node <T> current = front;
        while(current!=null){
            list.add(current.data);
            current = current.next;
        }
        return list ;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!!");
            return;
        }
        Node <T> current = front;
        while(current!=null){
            System.out.println(current.data);
            current = current.next;
        }
    }


}
