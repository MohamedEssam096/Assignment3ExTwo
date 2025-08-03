package AssignmentThree;

public class Student {
    String name;
    double gpa;
    int age;
    public Student (String name, Double gpa, int age){
        this.name=name;
        this.gpa=gpa;
        this.age=age;
    }
    public void Studying() {
        System.out.println(this.name + " is studying");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public void setAge(int age){
        this.age=age;
    }

    public double getGpa() {
        return gpa;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    public void displayInfo(){
        System.out.println("name "+ name);
        System.out.println("age "+age);
        System.out.println("GPA "+gpa);
    }
}
