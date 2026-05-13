
// import college.student;
// import school.student;

 import college.*;// import all classes from college package
 import school.*;// import all classes from school package

public class Demo17 {
    public static void main(String[] args) {
        school.student s1 = new school.student();
        s1.print();

        college.student S2 = new college.student();
        S2.print();
        teacher t1 = new teacher();
        t1.print();
         
    }
}
