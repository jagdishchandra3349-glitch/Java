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

        // System.out.println(s1.contains("eet"));
        // System.out.println(s1.indexOf('e'));

        // System.out.println(s1.startsWith("je"));

        // extraction:/ transformation:

        // System.out.println(s1.substring(1 , 3));
        // System.out.println(s1.toUpperCase());
        // System.out.println(s1.toLowerCase());

      //  System.out.println(s1.trim()); //remove spaces left and right 
      //  System.out.println(s1.strip()); // unicode friendly

      //  System.out.println(s1.repeat(3));
      //  System.out.println(s1.replace( 'e' , 'i'));
  
         
      // Split and join - imp
      
      //  String s3 = "Aditya - jeetu - pathak";
      //  String [] arr = s3.split("-");
      //  for(String s : arr)
      //  {
      //   System.out.println(s);
      //  }
    //  join:
    //  System.out.println(String.join("-"  , "a","b","c"));
      

        // conversion: another data type ->string:

        // String s4 = new String(String.valueOf(10));

        //  byte[] value =  s1.getBytes();
        //  for(byte i  :  value)
        //  {
        //   System.out.println(i + " ");
        //  }
      

      //  advance -> intern() , format()

      //  String s5 = new String("heelo");
      //   String s6 = s5.intern();
      //   System.out.println(s5==s6);

  
      // //  format
      // String name = "jeetu";
      // int age = 20;

      // System.out.println("Hello" + " " + name + " ," + "your age is" + " " + age);
      // System.out.println(String.format("hello %s , your age is %s" , name , age));
  
       
      StringBuilder sb = new StringBuilder();
      sb.append("jeetu");
      sb.append("singh");
      // 5+5 = 10
      
      // sb.insert(1 , "kke");
      // sb.delete(1, 3);

      // sb.replace(1, 3 , "km");
      // sb.reverse();
      // System.out.println(sb.charAt(4));
      // System.out.println(sb.length());


      //  sb.setCharAt(2 ,'k');
      // sb.append("world");
      // System.out.println(sb.capacity()); // 16 
        // sb.trimToSize(); //remove the unneccary space:
        //  System.out.println(sb.capacity());


      

        
    }
  }