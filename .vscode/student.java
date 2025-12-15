public class student{
    int rollno;
    String name;
    int age;
    void study(){
        System.out.println("Student is studying");
    }
}
class main{
    public static void main(String args[]){
        student s1=new student();
        s1.rollno=14;
        s1.name="xyz";
        s1.age=15;
        s1.study();
        System.out.print(s1.name);
        
    }
}