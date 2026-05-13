public class Demo25 {
      public static void main(String[] args)
      {
        // String s1 = "jeetu"; // literals
        // String s2 = "jeetu";
        // System.out.println(s1==s2);

        // String s3 = new String("Abhi");// using new operator

        // String s4 = new String("Abhi");
        // System.out.println(s3==s4);


       // // understanding literals and new 
       // // or string pool or heap allocation :

        // String s1 = "ja" + "va";//java
        // String s2 = "java";

        // String s1 = "ja";// lateral string pool
        // String s2 = s1 + "va";//run time in heap 
        // String s3 = "java"; // 
        // System.out.println(s2==s3);
        // string poll _. ja , va , java 
        // heap - > java

        // String s4 = "java";
        // String s5 = s1;

        String s6 = new String ("hello");
        String s7 = "hello";



        System.out.println(s6==s7);
      }
}