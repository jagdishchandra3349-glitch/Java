// public class Demo26 {
//       public static void main(String[] args) {
        // constructors
//         String s1 = new String();
//         String s2 = new String("hello");
        
//         String s3 = "aditya";
//         String s4 = new String(s3);
       
//         // char array
//         char[] arr = { 'j' , 'e' , 'e', 'e', 't', 'u'};
//         String s5 = new String(arr);

//         //  char array subset:
//         String s6 = new String(arr, 0 , 3);

//         // byte array:
//         byte[] arr2 = { 97 , 98 , 99};
//         String s7 = new String(arr2);

//         // string builder and string buffer:
       
//         StringBuilder sb = new StringBuilder("hello");
//         String s8 = new String(sb);

//         System.out.println(s8);


//       }
//

// string methods:Deep dive:
public class Demo26 {
      public static void main(String[] args) {
        // length and emptiness 
        String s1 = new String("jeetu");
        String s2 = new String("jeetu");

         
        // System.out.println(s1.length());// 5:
        // System.out.println(s1.isBlank()); // true:
        // System.out.println(s1.isEmpty()); // false:

      //  character access :->
      //  System.out.println(s1.charAt(2));

        // char[] arr = s1.toCharArray();


        // comparison:
        // System.out.println(s1 == s2); // false 
        // System.out.println(s1.equals(s2)); // compare values 
        // System.out.println(s1.equalsIgnoreCase(s2));// compare irresting of upper-lower case
       
        // lexigraphical comparison: ->dictonary ->- , + , 0 ;
        // System.out.println(s1.compareTo(s2))  ;

        // searching 

        System.out.println(s1.contains("eet"));

      
      }
    }