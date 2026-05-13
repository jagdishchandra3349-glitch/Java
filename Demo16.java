// public class Demo16 {
//     public static void main(String[] args)
//     {
//         BankAccount account = new BankAccount();
//         account.deposite(1000);
//         account.withdraw(100);
//        System.out.println( account.getbalance());

//         // account.balance = 10000; // this will give error because balance is private and cannot be accessed outside the class
//     }
// }

// class BankAccount{
//    private double balance;

//     lance +=amt;
//         }
//     }
//      public void withdraw(int amt)
//     {
//         if(amt > 0 && amt <= balance)
//         {
//             balance -= amt;
//         }
//     }
//     // getters / setters:
//     public double getbalance()
//     {
//         return  balance;
//     }
// }

public class Demo16 {
    public static void main(String[] args)
    {
         
      Student s1 = new Student("jeetu" , 2421 , 35 , "cgc");
    
    System.out.println(s1.getcollege());
     s1.setcollege("LPU");
    s1.setrollno(4545);
    System.out.println(s1.getcollege());
    System.out.println(s1.getrollNo());

    }
}
class Student{
   private String name ;
    private int rollNo;
    private int age;
    private String college;

     Student(String name , int rollNo , int age , String college)
    { 
        
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
        this.college = college;

    }

    //  we can access private using methods but putting certain conditions 
     
      public void Setname(String name)
      {
        
        this.name = name;
      }

      public String getcollege()
      {
        return college;
      }

    //   ask userr which college is he from 
    // if college is not idenitified he is not in college     
      public void setcollege(String college)
      {
        // validation->college name should be real
        // it should not empty:
        if(college == null || college.isEmpty())
        {
            System.out.println("Invalid college name");
            return;
        }
        this.college = college;
      }

      public void setrollno(int rollNo)
      {
           if(rollNo< 0 && rollNo > 10000)
           {
            System.out.println("Invalid roll number");
            return;
           }
           this.rollNo = rollNo;    
      }
      public int getrollNo()
      {
          return rollNo;
      }


    }