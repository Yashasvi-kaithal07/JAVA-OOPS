
public class _01_StudentTwo {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Rahul";
        s1.age = 20;

        Student s2 = new Student();
        s2.name = "Aman";
        s2.age = 21;

        System.out.println("Student 1");
        System.out.println("Name: " + s1.name);
        System.out.println("Age: " + s1.age);

        System.out.println();  //ye line space ke liye hai

        System.out.println("Student 2");
        System.out.println("Name: " + s2.name);
        System.out.println("Age: " + s2.age);
    }
}

class Student {
    String name;
    int age;
}

