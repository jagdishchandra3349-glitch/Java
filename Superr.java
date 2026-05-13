public class Superr {
    public static void main(String args[])
    {
    // Students s1 = new Students("jeet" , 33, 23421);
    Engineering e1 = new Engineering("jeetu"  , 13 , 242 ,"cgc");
    e1.print();

    }
}

class Students{
    String name ;
    int age;
    int rollNo;

   Students(String name , int age , int rollNo)
   {
       this.name = name;
       this.age = age;
       this.rollNo = rollNo;
   }
//    Students()
//    {
     
//    }
    void print()
    {
        System.out.println(name + " , " + age + " " + rollNo  );
    }

}
 class Engineering extends Students {
    String college;

   Engineering(String name, int age, int rollNo, String college)
     {
        super(name, age, rollNo);
        this.college = college;
     }
     
    void print()
    {
       super.print();
       System.out.println(college);
       S
    }

 }
