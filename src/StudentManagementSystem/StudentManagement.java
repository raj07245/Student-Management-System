package StudentManagementSystem;

//Operations(services)

import java.util.ArrayList;

public class StudentManagement {
    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student Added Successfully!");
    }

    //Display All Student
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student found!");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    //Search Student by ID
    public Student searchStudent(int id){
        for (Student s : students){
            if (s.getId()==id){
                return s;
            }
        }
        return null;
    }

    //Remove Student
    public void removeStudent(int id){
        Student s=searchStudent(id);
        if (s!=null){
            students.remove(s);
            System.out.println("Student Removed Successfully");
        }else {
            System.out.println("Student not Found!");
        }
    }

    //Update Student
    public void updateStudent(int id,String name,int age,String course){
        Student s=searchStudent(id);
        if (s!=null){
            s.setName(name);
            s.setAge(age);
            s.setCourse(course);
            System.out.println("Student Updated Successfully");
        }else {
            System.out.println("Student Not Found");
        }

    }

}
