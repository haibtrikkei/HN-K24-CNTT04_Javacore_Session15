package demo_bt_tonghop;

import java.util.Scanner;

public class PatientMangement {
    public static void main(String[] args) {
        int choose;
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=============== MENU =================");
            System.out.println("1. Đăng ký khám bệnh (Create)");
            System.out.println("2. Gọi khám bệnh (Delete/Update)");
            System.out.println("3. Xem danh sách hàng đợi (Read)");
            System.out.println("4. Tìm kiếm bệnh nhân (Search)");
            System.out.println("5. Sắp xếp hàng đợi (Sort)");
            System.out.println("6. Xem lịch sử điều trị");
            System.out.println("7. Thoát");
            System.out.println("Hãy chọn chức năng: ");
            choose = Integer.parseInt(sc.nextLine());
            switch (choose) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    System.exit(0);
            }
        }
    }
}
