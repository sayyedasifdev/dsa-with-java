package Student;
public class Student {
    // attributes
    private int id;
    private String name;
    private int age;

    
    public String setName(String name) {
       return  this.name = name;
    }

    public void getName(){
        System.out.println(this.name);
    }

    // perameterized ctor
    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
       // public Student(Student ctorobj) {
    // this.id = ctorobj.id;
    // this.name = ctorobj.name;
    // this.age = ctorobj.age;
    // }

    // methods/behaviour
    public void sleep() {
        System.out.println(name + " " + "Sleeping");
    }

 
}
