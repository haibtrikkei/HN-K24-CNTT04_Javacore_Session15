package demo_stack_array;

public class Stack1<T> {
    private T[] list;
    private int top;

    public Stack1(int size){
        list = (T[])new Object[size];
        top = -1;
    }

    public void push(T item){
        if(top == list.length - 1){
            System.out.println("Stack is full");
            return;
        }

        list[++top] = item;
    }

    public T pop(){
        if(top == -1){
            System.out.println("Stack is empty");
            return null;
        }
        return list[top--];
    }

    public T peek(){
        if(top == -1){
            System.out.println("Stack is empty");
            return null;
        }
        return list[top];
    }

    public boolean isEmpty(){
        return top == -1;
    }

    public int size(){
        return top+1;
    }
}
