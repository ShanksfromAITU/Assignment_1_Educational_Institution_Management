
public class Teacher {

    private String name;
    private String subject;
    private int experience;

    public Teacher(String name, String subject, int experience) {
        this.name = name;
        this.subject = subject;
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public int getExperience() {
        return experience;
    }

    public void displayInfo() {
        System.out.println(
                "Teacher: " + name +
                        ", Subject: " + subject +
                        ", Experience: " + experience + " years"
        );
    }
}
