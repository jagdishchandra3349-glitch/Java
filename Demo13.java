


//   class Student {
//     String name ;// -> instance variabels
//     int age ;
//     int rollNo;
//     String course ;

//     Student(String name , int age, int rollNo , String course) // -> parametrized constructor 
//     {
//     this.name = name; 
//     this.age = age;
//     this.rollNo = rollNo;
//      this.course = course;
//     }
//    Student() // -> default constructor
//   {
//     System.out.println("this is default constructor");
    
//   }
    

//     void markAttendence(){ // -> instance method 
//         System.out.println("attendence marked by" + name);
//     } 
//         void print()
//         {
//           System.out.println(name + " " + age + " " + rollNo + " " + course);
        
//         }
    

//   }


// public class Demo7 {
//     public static void main(String[]args)
// {
    
//      Student s1 = new Student("jagdish" , 27, 2421209 , "btech" );
//      Student s2 = new Student ();
//     //  s1.name = "jagdish";
//      s1.print();
//      s1.markAttendence();
//      System.out.println(s1.name); // -> default value of name is null
//      System.out.println(s1.age); 
//      System.out.println(s1.rollNo);// -> default value of age is 0
//    // default constructor is called when we create an object of the class and it initializes the instance variables with default values.                              
// }
// }
  
  // class Demo13 {
  //   public static void main(String[]args)
  //   {
  //     Student s1 = new Student();
  //     // Student s1 = new Student("jagdish");
  //     // Student s2 = new Student("jeetu" , 28);
  //     // Student s3 = new Student("jaggu" , 23 , 2421);
  //     // Student s4 = new Student("jaslari" , 28 , 2421);

  //     System.out.println(s1.name); // -> default value of name is null
  //     System.out.println(s1.age);   
  //     System.out.println(s1.rollNo);// -> default value of age is 0
  //      System.out.println(s1.course); // -> default value of course is null
  //   }

  // }


// class Student {
//     String name ;// -> instance variabels
//     int age ;
//     int rollNo;
//     String course ;
     
// in constructor we can connect all the constructors   and we can avoid code duplication and we can initialize the instance variables with default values using constructor chaining.
    //  we can also connect all construcotrs together
// Student (){
      //  this.name = "unknown";
      //  this.age = 0;  
      //  this.rollNo = 0;
      //  this.course = "unknown"; 
     
      //  this("unknown" , 0 , 0 , "unknown"); // -> constructor chaining
        // this("unknown"); // -> constructor chaining
        // System.out.println("i am in first constructor");
        //  };

    // Student(String name) // -> parametrized constructor 
    // {
      //  this(name , 0 , 0 , null);
    //   this(name ,0); // -> constructor chaining
    //     System.out.println("i am in second constructor");
    // }


    // Student(String name , int age) // -> parametrized constructor 
    // {
      //  this(name , age , 0  , null);  
    //     this(name , age , 0); // -> constructor chaining
    //     System.out.println("i am in third constructor");
    //     }
    
    // Student(String name , int age , int rollNo) // -> parametrized constructor 
    // {
      //  this(name , age , rollNo , null);
    //   this(name , age ,rollNo , "unknown"); // -> constructor chaining
    //   System.out.println("i am in fourth constructor");
    // }

     // this is called constructor chaining where we are calling one 
     // constructor from another constructor using this keyword and it helps
     //  to avoid code duplication and it also helps to initialize the
     //  instance variables with default values.
//      Student(String name , int age , int rollNo, String course) // -> parametrized constructor 
//     {
//        this.name = name;
//        this.age = age;
//        this.rollNo = rollNo;
//        this.course = course;
//         System.out.println("i am in fifth constructor");
//     }
  
//   void print()
//   {
//     System.out.println(name + " " + age + " " + rollNo + " " + course);
  
//   }
// }

 class Employee 
 {
  int id ;
  String name ;
  String department;
  double salary ;
  String status;
  String joiningdata;

// 3 ways to create an employeee:
// 1 : only name 
// 2 : name + department ;
// 3 : name + departement + salary
static int counter = 1000;
Employee(String name)
{
  // this.name = name ;
  // this.department = "general";
  // this.salary = 25000;
  
  this(name , "general");

}
Employee(String name , String department)
{
  // this.name = name ;
  // this.department = department;
  // this.salary = 25000;
  this(name , department , 25000);
  

}
 Employee(String name , String department , double salary)
 {
  id = counter ++;
   this.name = name;
   this.department = department;    
   this.salary = salary;
   status = "active";
   joiningdata = "01-01-2026";
 }

 void print()
 {
  System.out.println(id + " " + name + " " + department + " " + salary + " " + status + " " + joiningdata);   
 }

}

 public class Demo13{
  public static void main(String[] args)
  {
     Employee s1 = new Employee("John");
     Employee s2 = new Employee("jeetu " , "cec");
     Employee s3 = new Employee("rohit " , "coe" , 25000) ;

     s1.print();
     s2.print();
     s3.print();

  }
 }