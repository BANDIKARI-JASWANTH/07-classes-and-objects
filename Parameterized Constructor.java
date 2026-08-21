class ParameterizedConstructor {
    int rollNo;
    String name;
    double marks;

    ParameterizedConstructor(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        ParameterizedConstructor student =
                new ParameterizedConstructor(101, "Rahul", 85.5);

        student.display();
    }
}