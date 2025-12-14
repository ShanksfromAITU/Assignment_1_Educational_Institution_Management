public class Main {
    public static void main(String[] args) {

        Teacher t1 = new Teacher("Adilet Duman", "Discrete math", 10);
        Teacher t2 = new Teacher("Orazova Arailym", "OOP", 5);

        Student s1 = new Student("Toretay Ali", 18, 1.7);
        Student s2 = new Student("Mukhamedsharip Aibyn", 19, 3.5);

        Institution i1 = new Institution("AITU", "Astana");

        t1.display();
        t2.display();

        s1.display();
        s2.display();

        i1.display();
    }
}
