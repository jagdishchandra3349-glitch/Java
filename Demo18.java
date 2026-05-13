// types of inheritance 
// simple 
// multilevel 
// multiple 
// heirarchial

// public class Demo18 {
//       public static void main(String[] args) {
//         EnginneringStudent s1 = new EnginneringStudent();
//         s1.name = "sachin";
//         s1.age = 22;
//         s1.markAttendence();
//         s1.AttendLab();

//         Student s2 = new Student();
//         {
//             s2.markAttendence();
        
//         }
//       }  
        
// }  
    // simple inheritance/
//   parent(super class) -> child (subclass)
// multilevel ; A-B-C
/*  heirarhial  A
              /   \
             B     C
   */
//   multiple lf inheritance A->B , A->C  B->D , C->D  (diamond problem)
// NOT SUpported in java but can be achieved using interfaces. 
    
//  class Student { // parent  A 
//     String name;
//     int age;

//    public void markAttendence()
//     {
//         System.out.println("mark attendence");
//     }
//  }

//  class EnginneringStudent extends Student { //A-> B 

//     void AttendLab()
//     {
//         System.out.println("attend lab");   
//     }
//  }
  
// class MedicalStudent extends Student{ //A-> C 
//     void attendclinic()
//     {
//         System.out.println("attend clinic");
//     }
// }


//  class CseStudent extends EnginneringStudent{
//      void ITlab()
//      {
//         System.out.println("attend it lab");
//      }
//  }


