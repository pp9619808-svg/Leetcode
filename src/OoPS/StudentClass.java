package OoPS;

public class StudentClass {
    public static class Student{
        String name;
        int rno;
        double percent;
    }
    public static void main(String[] args){
        Student x=new Student();
        x.name="poonam";
        x.rno=43;
        x.percent=43.9;
        System.out.println(x.percent+5 );
    }
}
