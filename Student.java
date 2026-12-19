public class Student {
 String name;
 int rollNo;
 int marks;
 
 Student(String name, int rollNo, int marks){
    this.name = name;
    this.rollNo = rollNo;
    this.marks = marks;
 }

 void display() {
    IO.println("Name: " + name);
    IO.println("Roll No: " + rollNo);
    IO.println("Marks: " + marks);
 }
}
