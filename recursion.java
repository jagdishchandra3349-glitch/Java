public class recursion{
    public static void main(String[] args)
    { 
        int n = 5;
    //    add(n);
       int k = fib(n);
       System.out.println(k);
    }
    //   static void add(int i)
    //   {
    //      if(i == 0)
    //         return ;

    //     add(i-1);
    //     System.out.println(i);
    //     // 1 2 3 4 5  
       

        
    //   }

      static int fib(int num)
      {
        if(num == 0 || num ==1)
            return 1;

      return  fib(num-1) + fib(num-2);
      }
}
