
public class Demo2
{
    public static void main(String[] args) {
        int X = 20;
        // int n = 3;

         int roolNo[] = {1 , 4 ,2 };
    //    int  roolNo[] = new int[n];
       for(int i= 0 ; i< roolNo.length ; i++ )
       {
        roolNo[i] = X;
        X++;
        
       }
       for(int i= 0 ; i< roolNo.length ; i++ )
       {
        System.out.print(roolNo[i] + " ");
        
       }
      
    }
}