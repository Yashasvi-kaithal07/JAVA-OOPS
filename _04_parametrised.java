public class _04_parametrised {
    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 20);

        s1.display();
    }
}

    class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n; //this.name
        age = a;//this.age
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}
