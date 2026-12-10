public class _02_Constructor {
    public static void main(String[] args) {

        Student s1 = new Student();

        System.out.println(s1.name);
        System.out.println(s1.age);
    }
}

// class Student {
//     String name;
//     int age;
// }
class Student {
    String name;
    int age;

    Student() {
        System.out.println("Constructor called");
    }
}
