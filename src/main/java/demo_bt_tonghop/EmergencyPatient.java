package demo_bt_tonghop;

import java.util.Stack;

public class EmergencyPatient extends Patient {
   private int priorityLevel;

    public EmergencyPatient() {
    }

    public EmergencyPatient(int id, String fullName, int age, String medicalCondition, Stack<String> history, int priorityLevel) {
        super(id, fullName, age, medicalCondition, history);
        this.priorityLevel = priorityLevel;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(int priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Priority Level: "+getPriorityLevel());
    }
}
