// nested classes

public class Demo20 {
    public static void main(String[] args) {
        // Outer O = new Outer();
        // Outer.Inner i = new Outer.Inner(O);
        // i.fun( );
        // i.fun2();

        BankAccount acc = new BankAccount();
       double interest = acc.ComputeInterest(1000);
         System.out.println("Interest: " + interest);

//         we dont have to create object of outer class to create object 
//         of inner class because inner class is static. if inner
//          class is non static then we have to create object of outer class to create object of inner class.
    }
}
 
// class Outer {
    
//       int x = 3;
                                                                                                                                                        
//     static class Inner{
//         
//          Outer outer ;
//         Inner(Outer outer)
//         {
//              this.outer  = outer;
//             // constructor implementation
//         }
//         void fun()
//         {
//             System.out.println("hello from inner class" +" " + outer.x +); // we cannot access non static member of outer class in static inner class
//         }
//         static void fun2()
//         {
//             System.out.println("hello from static method of inner class");
//         }
//     }
// }


       class BankAccount{

        private static class Interest{
           static double calculateYearly(double principal, double rate, int time)
            {
                return (principal * rate * time) / 100;
            }   
            
            static double calculatemonthly (double principal, double rate, int time)
            {
                return (principal * rate * time) / 100;
            }   
            // this class access have every method inside 
            // bank account
        }
    

        public double  ComputeInterest( double principal )
        {
          return Interest.calculateYearly(principal,6.5,  1);
        }
            
       
       }

    // //    use case of static nested class :
    // // 1 :as helper class : if we have some utility methods that are only 
    // // used by the outer class, we can define them in a static nested
    // //  class to keep them organized and encapsulated.
    // //  2: in builder design pattern : 
    // // # 3 : if you want to have static methods inside a nested class:
    // // 4 request / respoonse DTOz

    
 




    // public class Demo20{
    //     public static void main(String[] args)
    //     {
    //       Outer outer = new Outer();
    //       Outer.Inner inner = outer.new Inner();
    //        inner.fun();
    //        inner.fun2();
    //        Outer.Inner.fun2();
    //     }
    // }

    // class Outer{
    //      int age ;
    //      int x = 2;

    //     class Inner{
    //         int x = 3;
    //         void fun()
    //         {
    //             System.out.println("hello from inner class" + " "  + " " + x); // we can access non static member of outer class in non static inner class
    //             System.out.println("hello from inner class" + " "  + Outer.this.x); // we can access non static inner class
    //         }

    //         static void fun2()
    //         {
    //             System.out.println("hello from static method of inner class");
    //         }   
    //     }
    // }

    

