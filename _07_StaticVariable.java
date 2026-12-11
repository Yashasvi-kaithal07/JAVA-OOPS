public class _07_StaticVariable {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Rahul";
        s2.name = "Aman";

        System.out.println(s1.name);
        System.out.println(s2.name);

        System.out.println(s1.college);
    }
}
class Student {

    String name;

    static String college = "ABC College";
}
