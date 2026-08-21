class Student {
    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    Student(Student s) {
        this.rollNo = s.rollNo;
        this.name = s.name;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Student student1 = new Student(101, "Rahul");
        Student student2 = new Student(student1);

        System.out.println("Original Student:");
        student1.display();

        System.out.println("\nCopied Student:");
        student2.display();
    }
}