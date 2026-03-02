package demo_queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class Demo_ArrayDequeue {
    public static void main(String[] args) {
        Queue<String> queue2 = new ArrayDeque<>();

        queue2.offer("One");
        queue2.offer("Two");
        queue2.offer("Three");
        queue2.offer("Four");
        queue2.offer("Five");
        queue2.offer("Six");

        System.out.println("Số phần tử: "+queue2.size()); // 6
        System.out.println("Phần tử ở đầu: "+queue2.peek());  // One
        System.out.println("Lấy phần tử theo poll 1: "+queue2.poll()); // One
        System.out.println("Lấy phần tử theo poll 2: "+queue2.poll()); // Two
    }
}
