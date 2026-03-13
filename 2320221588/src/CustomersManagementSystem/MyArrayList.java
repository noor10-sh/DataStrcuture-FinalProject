/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

public class MyArrayList<T> {
    private Object[] items ;
    private int size;
    private int capacity;

    public MyArrayList() {
        this.items = new Object[capacity];
        this.size = 0;
        this.capacity=0;
    }
    public void addItems(T item){
        if(size==capacity){
           resize();
        }
  
        items[size] = item;
        size++;
    }
    public void resize(){
        Object[] newArray = new Object[items.length*2];
        for (int i = 0; i < items.length; i++) {
            newArray[i]=items[i];
            
        }
        items = newArray;
    }
    
    public T get(int index){
        if (index>size||index<0) {
            throw new IndexOutOfBoundsException("Index Out Of Range!!");
        }
        return (T) items[index];
    }
    public void displayAll(){
        for (int i = 0; i < size; i++) {
            System.out.println(items[i]);
            
        }
    }
    public int size(){
        return this.size;
    }
    public boolean isEmpty(){
        return size==0;
    }
    
    public Customer getData(int index){
        if (index <0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bound ");
        }
        return (Customer) items[index];
    }
    
}
