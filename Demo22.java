public class Demo22 {
    public static void main (String[] args)
    {
         Student s1 = new Student();
         s1.name = "jeet";
         s1.age = 22;
        //  System.out.println(s1.toString());
         
         Student s2 = new Student();
         s2.name = "jeet";
         s2.age = 22;
   
        //  System.out.println(s1.equals(s2));
        //  System.out.println(s1.hashCode() == s2.hashCode());

        //  get class 
        //  System.out.println(s2.getClass().getName());
        System.out.println(s1 instanceof Student);

    }

}
// internally class Student extends object 
class Student{
    String name;
    int age ;
//   @Override

//   public String toString()
//   {
//     return (name + " , " + age);
//   }

@Override
   public boolean equals(Object obj)
   {

     if(obj == null)
        return false;


     Student s = (Student) obj;

     return (this.name == s.name  && this.age == s.age);
   }

@ Override
  public int hashCode(){
     int result = 17;
     result = result * 31 + age;
     result = result * 31 + ((name == null) ? 0 : name.hashCode());

     return result;
  }


    
}

