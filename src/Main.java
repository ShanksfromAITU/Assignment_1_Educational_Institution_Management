public class Main {
    public static void main(String[] args) {

        Teacher t1 = new Teacher("", "Math", 10);
        Teacher t2 = new Teacher("Ms. Brown", "Physics", 5);

        Student s1 = new Student("Ali", 18, 3.5);
        Student s2 = new Student("Dias", 19, 3.8);

        Institution i1 = new Institution("AITU", "Astana");

        t1.displayInfo();
        t2.displayInfo();

        s1.displayInfo();
        s2.displayInfo();

        i1.displayInfo();
    }
}
