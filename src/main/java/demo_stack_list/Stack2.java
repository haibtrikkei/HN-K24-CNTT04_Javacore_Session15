package demo_stack_list;

import java.util.ArrayList;
import java.util.List;

public class Stack2 <T>{
    List<T> list;
    public Stack2(){
        list = new ArrayList<T>();
    }

    public void push(T obj){
        list.add(obj);
    }
    public T pop(){
        if(list.isEmpty()){
            System.out.println("Stack is empty!");
            return null;
        }
        return list.remove(list.size()-1);
    }
    public T peek(){
        if(list.isEmpty()){
            System.out.println("Stack is empty!");
            return null;
        }
        return list.get(list.size()-1);
    }

    public boolean isEmpty(){
        return list.isEmpty();
    }
    public int size(){
        return list.size();
    }
}
