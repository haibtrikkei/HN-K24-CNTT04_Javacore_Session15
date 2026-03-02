package demo_queue;

public class Demo_CaiDatQueue_Mang {
    public static void main(String[] args) {
        CaiDatQueue_Mang<Integer> obj = new CaiDatQueue_Mang<>(100);

        obj.offer(1);
        obj.offer(2);
        obj.offer(3);
        obj.offer(4);

        System.out.println("Số phần tử: "+obj.size()); // 4
        System.out.println("Phần tử ở đầu queue: "+obj.peek()); // 1
        System.out.println("Lấy phần tử theo poll 1: "+obj.poll()); // 1
        System.out.println("Lấy phần tử theo poll 2: "+obj.poll()); // 2
        System.out.println("Số phần tử: "+obj.size()); // 2
    }
}
