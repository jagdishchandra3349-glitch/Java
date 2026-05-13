public class Demo14 {
//  there is no callby reference in java but there is call by value and call by reference is not possible in java because java does not support pointers and it does not allow us to manipulate the memory directly.
    public static void main(String[]args)
    {
        random r1 = new random(5, 4);
        random r2  = new random(r1);// deep copy -> it creates a new object in memory and copies the values of the instance variables from the original object to the new object and any changes made to the object through one reference variable will not be reflected in the other reference variable because they point to different objects in memory.
        random r3 = r1;// shallow copy -> it creates a new reference variable that points to the same object in memory and any changes made to the object through one reference variable will be reflected in the other reference variable because they both point to the same object in memory.
    

        System.out.println(r1.x + " " + r1.y);
        System.out.println(r2.x + " " + r2.y);
        System.out.println(r3.x + " " + r3.y);

        addTen(r1);
        System.out.println(r1.x + " " + r1.y);
    }
      static void addTen(random r)
       {
       r.x = r.x + 10;
        r.y = r.y + 10; 
   }
}

 class random {
    int x ;
    int y ;

    random(int x , int y)
    {
       this.x = x;
         this.y = y;
    }
    random(random r)
    {
        this.x = r.x + 15;
        this.y = r.y + 20;       

    }
 
      }
 
