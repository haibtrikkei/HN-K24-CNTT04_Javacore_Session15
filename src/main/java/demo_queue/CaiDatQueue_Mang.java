package demo_queue;

public class CaiDatQueue_Mang<T> {
    private T[] list;
    int front , rear;

    public CaiDatQueue_Mang(int size){
        list = (T[])new Object[size];
        front = 0;
        rear = -1;
    }

    public void offer(T item){
        if(rear == list.length-1){
            System.out.println("Queue is full");
            return;
        }
        list[++rear] = item;
    }

    public T peek(){
        if(rear == -1){
            System.out.println("Queue is empty");
            return null;
        }
        return list[front];
    }

    public T poll(){
        if(rear == -1){
            System.out.println("Queue is empty");
            return null;
        }
        return list[front++];
    }

    public int size(){
        if(rear == -1){
            return 0;
        }
        return rear - front + 1;
    }

    public boolean isEmpty(){
        return rear == -1;
    }
}
