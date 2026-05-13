import java.util.ArrayList;
import java.util.List;
import java.util.PrimitiveIterator;

public class project {
 public static void main(String[] args) {
    System.out.println("Student management System");

    College C1 = new College("CGC" , "LDH");
   
   List<Student>students = new ArrayList<>();
    Student s1 = new Student("Jagdish" , 33 , C1);
    Student s2 = new Student("kamal" , 33 , C1);
    students.add(s1);
    students.add(s2);

    for(Student s : students)
    {
        System.out.println(s.getname() + " " + s.age() + " " + s.getcollege().name);
    }

        
 }
}


     class College{
        private String name;
        private String address;
        College(String name , String address)
        {
            this.name = name;
            this.address = address; 
            
        }   
     }

     class Student{
        private String name;
        private int age ;
        private College college; /// access nested object
        Student(String name , int age , College collelge) 
        
        {
            this.name = name;
            this.age = age; 
            this.college = college;
        }

        public String getname()
        {
            return name;
        }
        public int age()
        {
            return age;
        }
        public College getcollege()
        {
            return college;
        }   
     }