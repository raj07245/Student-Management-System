package StudentManagementSystem;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StudentManagement sm=new StudentManagement();

        while (true){
            System.out.println("\n======== Student Management System ========");
            System.out.println("1. Add Student ");
            System.out.println("2. Display All Students ");
            System.out.println("3. Search Student ");
            System.out.println("4. Remove Student ");
            System.out.println("5. Update Student ");
            System.out.println("6. Exit ");
            System.out.println("Enter Your choice: ");
            int choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Name: ");
                    String name=sc.nextLine();

                    System.out.println("Enter Age: ");
                    int age=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Course: ");
                    String course=sc.nextLine();

                    sm.addStudent(new Student(id,name,age,course));
                    break;

                case 2:
                    sm.displayStudents();
                    break;

                case 3:
                    System.out.println("Enter ID to search: ");
                    int searchId=sc.nextInt();
                    Student result = sm.searchStudent(searchId);
                    if (result!=null){
                        System.out.println(result);
                    }else
                        System.out.println("Student Not Found");

                case 4:
                    System.out.println("Enter ID to remove: ");
                    int removeId=sc.nextInt();
                    sm.removeStudent(removeId);
                    break;

                case 5:
                    System.out.println("Enter ID to update: ");
                    int updateId=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter New Name: ");
                    String newName=sc.nextLine();

                    System.out.println("Enter New Age: ");
                    int newAge=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter New Course: ");
                    String newCourse=sc.nextLine();

                    sm.updateStudent(updateId,newName,newAge,newCourse);
                    break;

                case 6:
                    System.out.println("Exiting Program....");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }

        }
    }
}
