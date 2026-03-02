package demo_bt_tonghop;

import java.util.*;

public class Management implements IManagement {
    private Queue<Patient> listPatients;
    private Queue<EmergencyPatient> listEmergencyPatients;

    public Management() {
        listPatients = new PriorityQueue<>();
        listEmergencyPatients = new PriorityQueue<>(
                (p1,p2)->p2.getPriorityLevel()-p1.getPriorityLevel()
        );
    }

    @Override
    public void add() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập mã bệnh nhân: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập tên bệnh nhân: ");
        String fullName = sc.nextLine();
        System.out.println("Nhập tuổi bệnh nhân: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.println("Tình trạng bệnh: ");
        String medicalCondition = sc.nextLine();
        Stack<String> data = new Stack<>();
        System.out.println("Lần khám hoặc tên thuốc gần nhất: ");
        data.push(sc.nextLine());

        System.out.println("Thêm bệnh nhân thường hay bệnh nhân cấp cứu (1 - BN thường | 2 - BN cấp cứu)? ");

        int patientType = Integer.parseInt(sc.nextLine());
        switch (patientType) {
            case 1:
                Patient patient = new Patient();
                patient.setId(id);
                patient.setFullName(fullName);
                patient.setAge(age);
                patient.setMedicalCondition(medicalCondition);
                patient.setHistory(data);
                listPatients.offer(patient);
                break;
            case 2:
                EmergencyPatient emergencyPatient = new EmergencyPatient();
                emergencyPatient.setId(id);
                emergencyPatient.setFullName(fullName);
                emergencyPatient.setAge(age);
                emergencyPatient.setMedicalCondition(medicalCondition);
                emergencyPatient.setHistory(data);
                System.out.println("Cấp độ cấp cứu: ");
                emergencyPatient.setPriorityLevel(Integer.parseInt(sc.nextLine()));
                listEmergencyPatients.offer(emergencyPatient);
                break;
            default:
                System.out.println("Kiểu bệnh nhân không đúng");
        }
    }

    @Override
    public void display() {
        System.out.println("Danh sách bệnh nhân đang chờ: ");
        System.out.println("Danh sách bệnh nhân cấp cứu: ");
        for(EmergencyPatient patient : listEmergencyPatients){
            System.out.println("------------------------");
            patient.showInfo();
        }
        System.out.println("Danh sách bệnh nhân thường: ");
        for(Patient patient : listPatients){
            System.out.println("------------------------");
            patient.showInfo();
        }
    }

    @Override
    public void search() {

    }

    @Override
    public void sort() {

    }
}
