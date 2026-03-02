package demo_baitap;

import java.util.Scanner;
import java.util.Stack;

public class BaiTapThucHanh {
    public static void main(String[] args) {
        String expression;
        System.out.println("Nhập vào 1 biểu thức cần kiểm tra: ");
        Scanner sc = new Scanner(System.in);
        expression = sc.nextLine();

        Stack<String> list  = new Stack<>();

        for(int i=0;i<expression.length();i++){
            if(expression.charAt(i)=='('){
                list.push("(");
            }else if(expression.charAt(i)==')'){
                list.pop();
            }
        }
        if(list.isEmpty()){
            System.out.println("Biểu thức này hợp lệ");
        }else{
            System.out.println("Biểu thức này không hợp lệ");
        }
    }
}
