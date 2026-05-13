  
// abstract class car:
// public class Demo19 {
//     public static void main(String[] args) {
//         car c = new ElectricCar();
//         c.Start();
//         c.accelerate();
//         c.brake();
//     }
// }

// abstract class car {
//     void Start()
//     {
//         System.out.println("car started");
//     }
//    abstract void accelerate();//define 
    
//    abstract void brake();
   
// }

// class FuelCar extends car
// {
//     @Override
//   void accelerate()//declare
//   {
//     System.out.println("fuel car is accelerating");
//   }
//   @Override
//   void brake()
//   {
//     System.out.println("fuel car is braking");
//   }

// }
// class ElectricCar extends car
// {
//     void accelerate()
//     {
//         System.out.println("electric car is accelerating");
//     }
//     void brake()
//     {
//       System.out.println("electric car is braking");
//     }

// }


// interface 
// 


// static 

// public class Demo19 {
//     public static void main(String[] args) {
//     A a = new B();

//     // a.fun();
//     System.out.println(a.getx());
        
//     }
// }

// a is associated with class A and fun() is a static method of class A, so it will call the fun() method of class A only. 
// class A{
//      void fun()
//     {
//         System.out.println("HEELO");
//     }
//     private void  fun2()
//     {
//         System.out.print("KK");
//     }
//    final void fun3()
//    {
//     System.out.println("final method");
//    }

// }
// class B extends A   {
//      void fun()
//     {
//         System.out.println("BYE");
//     }   
//      void fun2()
//     {
//         System.out.print("JJ");
//     }
    //  void fun3()
    //  {
    //     System.out.println("final method in class B");
    //  }
// }

// static method can not be override because it is belong to class not with objects 
// Private method cannot be overriden :
// final keyword can not be override because it is constant and can not be change
//  fields and variabel can not be overriden 

//  we can inherit the class but we can not override the method because it is final and can not be change so it will call the method of class A only
// final class A {
//      int getx()
//      {
//         return 10;
//      }
// }
// class B extends A {
//     int getx() 
//     {
//         return 20;
//     }   
// }   

// autoboxing : 
// 1 in assignments:
//  2 in methods calls
// 3 arithmatic operation:
// public class Demo19 {
//     public static void main(String[] args)
//     {
        // autoboxing : converting primitive data type to wrapper class object
        // int x = 10 ; 
        // Integer y = x; // autoboxing
        // integer = integer.valueof(x);


        // System.out.println(y);

        // unboxing : converting wrapper class object to primitive data type
    //     Integer a = 120;
    //     int b = a; // unboxing
    //     System.out.println(b);

    //     Integer x = 40;
    //     printInteger(x);
    // }
    //  static void printInteger(int i)
    //  {
    //     System.out.println(i);
    //  }
    
//   Integer a = 10;
//   Integer b = 20;
//   int sum = a + b;
//   System.out.println(sum);
//     }
// }



public class Demo19 {
    public static void main(String[] args)
    {  
         
         Animal a = new Dog("brudno");
         a.makeSound();
         a.sleep();
         Animal.age();
        //  a.name();
    }
}
//   abstract class Animal{
//     String name ;
//     Animal(String name )
//     {
//         this.name = name;
//     }
//     abstract void makeSound();

//    final void sleep()
//     {
//         System.out.println("Animal is sleeping");
//     }   
//     static void age(){
//           System.out.println("12");
//     }

//     private void eat(){
//         System.out.println("hellot ");
               
//     }
//  }

//  class Dog extends Animal {

    
//     Dog(String name) {
//         super(name);
//     }
//     void name()
//     {
//         System.out.println("Dog name is " + name);
//     }   

//     @Override
//     void makeSound(){
//         System.out.println("Dog barks");
//     }

//  }
//  class Cat extends Animal{
    
//     Cat(String name) {
//         super(name);
//         //TODO Auto-generated constructor stub
//     }

//     @Override
//     void makeSound(){
//         System.out.println("Cat meows");
//     }   
//  }

//  Q1 - can abstract classes have constructor>- yes;
//  Q2 - can absract clases be final: ->no :
//  Q3 - can abstract class have static method : yes
//  q4 - can abstract class have private method :yes they 
// but they dont have abstract method to private
//  q5: can abstract classed have final method -?yes but not abstract:
// q6:. can abstract classes have no abstract method >- yes:when we dont 
//    want to create object of parent class:

  abstract class Animal{
    String name ;
   Animal(String name)
   {
    this.name = name;
   }

   static void sleep()
   {
    System.out.println("sleeping");
   }

    abstract void makesound();



 }
   class Dog extends Animal {
       
     Dog(String name)
     {
        super(name);
     }
    public void makesound()
    {
        System.out.println("sound");
    }
   }