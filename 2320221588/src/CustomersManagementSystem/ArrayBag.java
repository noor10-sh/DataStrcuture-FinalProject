/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CustomersManagementSystem;

import java.util.ArrayList;

public class ArrayBag<T> {
    private ArrayList<T> items;
    public ArrayBag(){
        items = new ArrayList<>();
    }
   public void add(T item){
       items.add(item);
   }
public boolean isEmpty(){
    return items.isEmpty();
}
public int size (){
    return items.size();
}
    public ArrayList<T> toList(){
      return items;  
    }
    public void display(){
        for(T item : items)
            System.out.println(item);
    }

}
