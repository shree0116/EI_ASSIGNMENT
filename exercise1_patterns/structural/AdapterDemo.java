package com.ei.patterns.structural;

class LegacyStudent {
    public String getStudentName() { return "Old System Student"; }
}

interface Student {
    String getName();
}

class StudentAdapter implements Student {
    private LegacyStudent legacy;
    public StudentAdapter(LegacyStudent legacy) { this.legacy = legacy; }
    public String getName() { return legacy.getStudentName(); }
}

public class AdapterDemo {
    public static void main(String[] args) {
        LegacyStudent legacy = new LegacyStudent();
        Student student = new StudentAdapter(legacy);
        System.out.println("Student Name: " + student.getName());
    }
}
