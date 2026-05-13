@Override
   public boolean equals(Object obj)
   {

     if(obj == null)
        return false;


     Student s = (Student) obj;

     return (this.name == s.name  && this.age == s.age);
   }