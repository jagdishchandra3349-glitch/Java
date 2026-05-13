public class practice {
    public static void main(String[] args) {
         animal a = new animal();
         animal d = new dog();

        

        System.out.println(a.getClass().getName());
        System.out.println(d.getClass().getName());
        System.out.println(a instanceof animal);
        System.out.println(d instanceof animal);
    }
}

class animal 
{
   void sound()
   {
    System.out.println("animal sound");
   }
}
class dog extends animal
{
    @Override
    void sound()
    {
        System.out.println(" sound");
    }
   void barks()
   {
    System.out.println("bark-bark");
   }
}
