public class Demo {
    public static void main( String[] args)
    {
    //    System.out.println( "Hello world!");

    //    integer , short , long , byte
      // float f = 23.32f;
      // double  e = 323.32332;
    //   byte b = 5;
      // byte b = 0b101;
      // short c = 123;
      // long d = 3333535;
      // int i = 1000;

//       char k = 'a'; // integer -> binary ->store
//       System.out.println("integers values:->" + b+  " , " + c + " ," + i + " ," + d ) ;
//       System.out.println("floating values:->" + f + " ,"  + e);
//       System.out.println("character value:->" + k);
//     }
// }

      //  implict conversion:
      //  byte to int:
      //  byte b = 126 ; 
      //   int i = b ;
      //   System.out.println(i);
        
        // char to int:
        //  char c = 'a';
        //  int i = c ; // 
        //  System.out.println(i);

        // explict conversion:
          // int - 32 bit , byte - 8 bit;
        // int i = 300;
        // byte b = (byte) (i);
        // System.out.println(b);

        // truncating conversion:

        // float b =  16.25f;
        // int i ;
        // i = (int)b;
        // System.out.println(i);

        // byte b = 50 ; 
        // b = (byte)(b*2);
        // System.out.println(b);
        // arithmetic operatoers;
    //      int a = 10 ; 
    //      int b = 20 ;  
    //      int c = a*b;
    //      int d = a-b;
    //      int e = b/a;
    //      int i = 10 ;
    //      i++;
    //      System.out.println(c + " , " + d + " , " + e +" , " + i);

        //  int j = 7;
        //  j++;
        //  ++j;
// INT _ MAX 
        //  int k = j++;
        //  int l = ++j;
        //  System.out.println(k + ", " + j+ " , " + j + " ," + l);
         
    // shift operator:
     int g = 4;  //00000000 00000000 00000000 000000000
                // 00000000 00000000 000 00000 00000010
                //10000000 00000000 00000000 00000000 
     g = g>>1;
    //  g = g<<30;
     System.out.println(g);

    } 
    }