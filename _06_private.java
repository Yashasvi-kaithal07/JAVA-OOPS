public class _06_private {
    public static void main(String[] args) {
        Student s = new Student();

        s.setAge(20);

        System.out.println(s.getAge());
    }
} 
class Student {
    private int age;

    // Setter
    void setAge(int a) {
        this.age = a;
    }

    // Getter
    int getAge() {
        return age;
    }
}
