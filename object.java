class ObjectDemo {
    int number;
    String name;

    void display() {
        System.out.println("Number: " + number);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        ObjectDemo obj = new ObjectDemo();

        obj.number = 10;
        obj.name = "Java";

        obj.display();
    }
}