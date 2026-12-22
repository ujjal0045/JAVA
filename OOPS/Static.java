package OOPS;

public class Static {
  public static void main(String[] args) {
    StudentStatic s1 = new StudentStatic();
    StudentStatic.schoolName = "DAV";
    s1.setter("UJJal", 1);
    System.out.println(s1.getter());
  }
}

class StudentStatic{
  int roll;
  String name;
  static String schoolName;
  void setter(String name,int roll){
    this.name = name;
    this.roll = roll;
  }
  String getter(){
    return "Student name : " + name + "Rollno: "+roll;
  }
}
