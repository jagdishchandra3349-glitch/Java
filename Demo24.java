public class Demo24 {
    public static void main(String[] args)
    {
    //   Payment p = new CreditCard();
    //   p.pay();    }

    // MathConstant c  = new Random();
    // c.fun();

//     StreetDog a = new StreetDog();
//     a.eat();
//     a.bark();
  
  //  Vehicle c = new Car();
  //  c.drive();
   
    D d = new D(); 
     d.fun();


 }
}

//  interface Payment{
//     void pay();
//  }
//  class CreditCard implements Payment {
//     @Override
//     public void pay()
//     {
//         System.out.println("paying via credit card" );
//     }
//  }
//  class Debitcard implements Payment {
//     @Override
//     public void pay()
//     {
//         System.out.println("paying via Debit card" );
//     }
//  }


// interface MathConstant{
//     double PI_VALUE = 3.14;
//     int VALUE = 10;

//     void fun();
// }


// class Random implements MathConstant{
//     @Override
//     public  void fun()
//     {
//         System.out.println(PI_VALUE);
//     }
// }

//  multiple inheritance : 
// interface A {
//    void fun(); 
   
// }

// interface B {
//  void fun2();
// }

// class C  implements  A , B  {
//     @Override 
//     public void fun()
//     {

//     }
//     public void fun2()
//     {
         
//     }

// }

// interface Animal {
//     void eat();
// }
// interface Dog extends Animal{
//     void bark();
// }
// interface CAT extends Animal{
//     void Sound();
// }

// class StreetDog implements Dog , CAT {
//      @override
//      public void eat()
//      {
//         System.out.println("eating");
//      }
//      public void bark()
//      {
//         System.out.println("baking");
//      }
//     public void Sound()
//    {
//     System.out.println("meow");
//    }
// }



// After java 8 :  default method + static methods:
// from java 9 : private method also included:

  // interface Vehicle {
  //   default void drive()
  //   {
  //       System.out.println("vehicle is driving");
  //       accelerate();
  //   }
  //   static void brake()
  // {
  //   System.out.println("brake");
  // }

  //  private void accelerate()
  //  {
  //   System.out.println("vehicle is accelerating");
  //  }
  // }

  // class Car implements Vehicle 
  // {
//     @override
//    public void drive()
//     {
//         System.out.println("car is driving");
//     }

  // }


  // mutiple inheritance 


  //  interface A {
  //   void fun();
  //  }
  //  interface B extends A {
  
  //    default void fun()
  //    {
  //     System.out.println("B");
  //    }
  //  }


  //  interface C extends A {
  //   default   void fun()
  //   {
  //     System.out.println("C");
  //   }
  //  }

  //  class D implements  B , C 
  //  {
  //       @Override 
  //       public void fun()
  //       {
  //         B.super.fun();
  //         C.super.fun();
  //       }
  //  }


  // JAVA RESOLUTION PRIORITY RULE:
  // give priority to class when class and interface have same function : 
  interface A {
    default void fun()
    {
      System.out.println("inside a ");
    }

  }
  class B {
    public void fun()
    {
      System.out.println("inside B");
    }
  }
  class D extends B implements A{

  }