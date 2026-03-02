package demo_stack_array;

public class Main {
    public static void main(String[] args) {
        Stack1<Integer> obj = new Stack1<>(100);

        obj.push(1);
        obj.push(2);
        obj.push(3);

        System.out.println("Số phần tử: "+obj.size());
        System.out.println("Phần tử ở đầu của stack: "+obj.peek());
        System.out.println("Lấy phần tử theo pop 1: "+obj.pop());
        System.out.println("Lấy phần tử theo pop 2: "+obj.pop());

    }
}
