// java.lang package call itself automatically that contains system class:

// import java.util.Scanner;
// immutable class niche hai:

// public class Demo21 {
//     public static void main(String [] args)
//     {
//         Student s1 = new Student(33, "jagdish");
//         s1.setname("rohti");
//          String x = s1.getname();
//          s1.markattendence();
//          System.out.println(x); 
//     }
// }
    // {
    //     System.out.println("hello");
    //     Scanner sc = new Scanner(System.in);
    //     String name = sc.nextLine();//string
    //     // reasd a full line of input and stire it in a string :
    //     int age = sc.nextInt(); // int
    //     boolean x = sc.nextBoolean();

    //     println("hello " + name +"" +age +" "+x );
    // }
      








    //  not purely immutable class -> class whose object state can be change:
    
// public class Demo21 {
//     public static void main(String [] args)
//     {
//          College c1 = new College("cgc" , "ludhiana");
//         Student s1 = new Student(33, "jagdish" , c1);
     
        
//         //  String x = s1.getname();
//         //  int y = s1.getage();
         
//             s1.getcollege().name = "iit";
//          System.out.println( s1.getcollege().name);
         
        
//     }
//         //  System.out.println(x); 
//         //  System.out.println(y);
//     }

//   final class Student{
//        private final int age;
//        private final String name;
//        private final College  college;

//         Student(int age , String name , College college)
//         {
//             this.age = age;
//             this.name = name;
//             this.college = college;
//         }   
//         public int getage()
//         {
//             return age;
//         }
//         public String getname()
//         {
//             return name;
//         }
//         public College getcollege()
//         {
//             return college;
//         }
//     }
       
//  class College{
//     String name;
//     String address;
//     College(String name , String address)
//     {
//         this.name = name;
//         this.address = address; 
        
//     }
// }


// immutable class ->using defensive copy or getters
  
public class Demo21 {
    public static void main(String [] args)
    {
         College c1 = new College("cgc" , "ludhiana");
        Student s1 = new Student(33, "jagdish" , c1);
        
         System.out.println(s1.getcollege().name);
         c1.name = "iit";
    
         System.out.println( s1.getcollege().name);
        
        //   s1.getcollege().name = "iit";
        //   System.out.println( s1.getcollege().name);
    
         
        
    }
        
    }



    // deep copy -> when we create a new object and copy all the values of the original object to the new object including the objects that are referenced by the original object.

  final class Student{
       private final int age;
       private final String name;
       private final College  college;

        Student(int age , String name , College college)
        {
            this.age = age;
            this.name = name;
            this.college = new College(college.name , college.address); // -> defensive copy
            // this.college = college; // -> not defensive copy
        }   
        public int getage()
         {
            return age;
        }
        public String getname()
        {
            return name;
        }
        public College getcollege()
        {
            return new College(college.name , college.address); // -> defensive copy
                
        }
    }
       
 class College{
    String name;
    String address;
    College(String name , String address)
    {
        this.name = name;
        this.address = address; 
        
    }
}