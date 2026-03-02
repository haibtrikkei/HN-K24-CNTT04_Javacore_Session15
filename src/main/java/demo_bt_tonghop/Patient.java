package demo_bt_tonghop;

import java.util.Stack;

public class Patient extends Person {
    private String medicalCondition;
    private Stack<String> history;

    public Patient() {
    }

    public Patient(int id, String fullName, int age, String medicalCondition, Stack<String> history) {
        super(id, fullName, age);
        this.medicalCondition = medicalCondition;
        this.history = history;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public Stack<String> getHistory() {
        return history;
    }

    public void setHistory(Stack<String> history) {
        this.history = history;
    }

    @Override
    public void showInfo() {
        System.out.println("Id: "+getId());
        System.out.println("Full name: "+getFullName());
        System.out.println("Age: "+getAge());
        System.out.println("Medical Condition: "+getMedicalCondition());
        System.out.println("History: "+getHistory());
    }
}
