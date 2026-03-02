package doi_nhi_phan;

import java.util.Scanner;
import java.util.Stack;

public class Chuyen_Doi_Nhi_Phan {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Nhập vào 1 số nguyên bất kỳ: ");
        n = sc.nextInt();

        int temp = n;
        while(temp>0){
            stack.push(temp%2);
            temp = temp/2;
        }

        System.out.println("Chuyển đổi số "+n+" sang nhị phân: ");
        while(!stack.isEmpty()){
            System.out.print(stack.pop());
        }
    }
}
