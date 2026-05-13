
public class Demo4
{
     // in ot
      static  int sums(int a , int b)
        {
            int add = a + b;
            return add;
        }
        // no IN, NO op
        static void greet()
        {
            System.out.println("hello");
        }
        // NO in , but op
        static int getnum()
        {
            return 10;
        }

        static int sum(int a , int b , int c)
        {
                return (a + b + c);
        }

       static int sum(double a , double b)
       {
        return (int)(a+b);
       }
       static void fun()
       {
           fun1();
           System.out.println("bye");
       }
       static void fun1()
       {
        fun3();
        System.out.println("hi");
       }
       static void fun3()
       {
        System.out.println("hoe");
       }

        public static void main(String[] args)
        {
        int i = 4; 
        int j = 10;
        int k = 20;
        int result = sums(i,j);
        System.out.println(result);
        greet();
        int res = getnum();
        System.out.println(res);

        int z = sum(i , j ,k);
        System.out.println(z);
        
         double a = 2.22 ;
         double b = 2.333;
          int ans =   sum(a , b);
        System.out.println(ans);
       
          fun();
        

    }

    // 
}
