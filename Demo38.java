//  functional interface comapartor and lambdas funtion

// import java.util.*;
// public class Demo38 {
//      public static void main(String [] args)
//      {
//        List<Student>list = new ArrayList<>();
//        list.add(new Student("jeetu" , 101 , 90));
//        list.add(new Student("jassi" , 102 , 80));
//        list.add(new Student("mohan" , 103 , 70));
//        list.add(new Student("Rohan" , 104 , 60));
 
       
//     Collections.sort(list , (s1, s2)-> s1.roolno - s2.roolno);// lambdas expression

//     for(Student s : list) 
//     {
//         System.out.println(s.name + " " + s.roolno + " " + s.marks);
//     }
//     }
// } 
// how we can passs function as a argument in a method:

// }
//  class SortByname implements Comparator<Student>{
//     @Override


//     public int compare(Student s1 , Student s2)
//     {
//         return s1.name.compareTo(s2.name);
//     }
//  }

//  class SortByrollno implements Comparator<Student>{
//     @Override
//     public int compare(Student s1 , Student s2)
//     {
//         return s1.roolno - s2.roolno;
//     }
//  }

//   class SortBymarks implements Comparator<Student>{
//     @Override
//     public int compare(Student s1 , Student s2)
//     {
//         return s1.marks - s2.marks;
//     }
//  }

// class Student {
//     String name;
//     int roolno;
//     int marks;

//     public Student(String name , int roolno , int marks)
//     {
//         this.name = name;
//         this.roolno = roolno;
//         this.marks = marks;
//     }
    // @Override
    //  public int CompareTo(student s1)
    //  {
    //     return this.marks - other.marks
    //  }

     
}

   