package demo_stack_list;

public class DemoStack2 {
    public static void main(String[] args) {
        Stack2<String> stack = new Stack2<>();

        stack.push("Bình");
        stack.push("Cường");
        stack.push("Tiến");
        stack.push("Đông");

        System.out.println("Số phần tử: "+stack.size());
        System.out.println("Phần tử ở đầu: "+stack.peek());
        System.out.println("Lấy theo pop 1: "+stack.pop());
        System.out.println("Lấy theo pop 2: "+stack.pop());
    }
}
