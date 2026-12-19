import java.util.*;

public class Main {
    public static void main(String[] args) {
        
     


        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        int choice;

        do {

        IO.println("============================");
        IO.println(" STUDENT MANAGEMENT SYSTEM");
        IO.println("============================");
        
        IO.println("1.Add Student");
        IO.println("2. View Student");
        IO.println("3. Search Student");
        IO.println("4. Update Student");
        IO.println("5. Delete Student");
        IO.println("6. Exit");
        
        IO.println("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                IO.println("Enter Student Name: ");
                String name = sc.next();

                IO.println("Enter Student Roll No: ");
                int rollNo = sc.nextInt();
                
                IO.println("Enter Student Marks: ");
                int marks = sc.nextInt();

                Student s = new Student(name, rollNo, marks);

                

                manager.addStudent(s);
                break;

             case 2:
                manager.viewStudents();
                
                break;

             case 3:
                IO.println("Enter Student Roll Number");
                int searchRoll = sc.nextInt();


                manager.searchStudent(searchRoll);
                break;
            
             case 4:
                IO.println("Enter Roll Number:");
                int updateRoll = sc.nextInt();

                IO.println("Enter New Name:");
                String newName = sc.next();

                IO.println("Enter New Marks:");
                int newMarks = sc.nextInt(); 

                manager.updateStudent(updateRoll, newName, newMarks);
                break;

             case 5:
                IO.println("Enter Student Roll Number:");
                int deleteRoll = sc.nextInt();

                
                manager.deleteStudent(deleteRoll);
                break;

             case 6:
                IO.println("Thank You!");
                break; 
        
            default:
                IO.println("Invalid Choise");
                break;

        }
               
        }while (choice != 6);

        sc.close();

    }
}
