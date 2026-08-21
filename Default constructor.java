class DefaultConstructor {
    int number;
    String name;

    DefaultConstructor() {
        number = 10;
        name = "Java";
    }

    void display() {
        System.out.println("Number: " + number);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        DefaultConstructor obj = new DefaultConstructor();
        obj.display();
    }
}