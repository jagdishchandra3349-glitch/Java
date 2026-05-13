
//    static : 
// 

// why main is static in java ?
// becuse jvm can directly call main method without
// creating object of class 

//  class Demo15 {

//     public static void main(String[] args)
//     {
//     Random r1 = new Random();
    
//      System.out.println(r1.PI);

//     //  final int x = 10;
//     //   x = 20 this will give error because x is final and cannot be reassigned
//     //   System.out.println(x);
      

//     }
//  }

//  class Random {

//      static final double PI ;// it is  static(class variable it is not part of object can be acces by static variable ) + final(constant)
//             static {
//             PI = 3.14;
//         }
 
    
//  }
// use of String[] args

// public class Demo15 {
//     public static void main(String[] args)
//     {
    
//         System.out.println("Number of arguments are" + " " + args.length);
          
//         for(int i = 0 ; i< args.length ; i++)
//      {
//             System.out.println( "Arguments " + i+  "=" + args[i]);
//         }   

//     }

// }