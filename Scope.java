public class Scope {
     
    // global scope:
     static String name = "jeetu";
    public static void main(String[] args)
    {
        // scope of variabel :
        int x = 4 ;
        int y = 2;

        System.out.println(x+" " +  y);
        fun();
        System.out.println(name);
    }
     static void fun()
     {
         int x = 3;
         int y = 1;
        System.out.println(x+" " +  y);
     }
}
