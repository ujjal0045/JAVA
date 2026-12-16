package OOPS;

public class CopyConstructor {
  public static void main(String[] args) {
    Student s1 = new Student();
    s1.rollno = 1;
    s1.name = "UJJal";
    s1.marks[0] = 100;
    s1.marks[1] = 99;
    Student s2  = new Student(s1);
    s1.marks[1] = 89;
    for(int i=0;i<s2.marks.length;i++){
      System.out.println(s2.marks[i]);
    }
  }
}
class Student{
  int rollno;
  String name;
  int marks[] ;
  // creating a copy constructor 
  // also a copy constructor it means the changes reflect in the second object also

  // Student(Student s1){
  //   marks = new int[2];
  //   this.rollno = s1.rollno;
  //   this.name = s1.name;
  //   this.marks = s1.marks;
  // }

  // Deep constructor 
  Student(Student s1){
    marks = new int[2];
    this.rollno = s1.rollno;
    this.name = s1.name;
    for(int i=0;i< marks.length;i++){
      this.marks[i] = s1.marks[i];
    }
  }

  // default constructor
  Student(){
    System.out.println("constructor is called");
  }
}