public class Demo6 {
     public static void main(String[] args) {
        student s1 = new student();

        student s2 = new student();
     
       s1.name = "jagdist";
       s1.age = 26;
       s1.rollNo = 24212;
       s1.course = "cgc";

       s2.name = "kamal";
        s2.age = 26;
       s2.rollNo = 24212;
       s2.course = "cgc";

       s1.markAttendence();
       s1.markAttendence();
       s1.print();
        s2.print();
     }
    }
     
      class student {
        String name ;
        int age ;
        int rollNo;
        String course ;

        void markAttendence(){
            System.out.println("attendence marked by" + name);
        }
        void print()
        {
          System.out.println(name + " " + age + " " + rollNo + " " + course);
        
        }


     
}
