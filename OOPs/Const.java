package OOPs;

public class Const {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("rajeev");
        Student s3 = new Student(189);
        Student s4 = new Student();
        s1.name = "singh";
        s1.roll = 89;
        s1.password = "tkn56";
        s1.marks[0]= 100;
        s1.marks[1]=90;
        s1.marks[2]=79;
        Student s5 = new Student(s1);
            s5.password = "hiim";
            for( int i =0; i<3;i++){
                System.out.println(s5.marks);
            }
        


    }
    
    
}
class Student{
    String name ;
    int roll;
    int marks[];

    
    String password;
    Student(){ //non parametrzed
     marks = new int[3];
        System.out.println("constructor is called");
    }
    Student(String name ){ // parametized contructor 
        marks = new int[3];
        this.name = name;
    }
    Student(int roll){
     marks = new int[3];
        this.roll = roll;
    }
    //copy constructor 
    Student (Student s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        this.marks= s1.marks;

    }


}
