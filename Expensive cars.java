import java.util.Scanner;

class ExpensiveCars {
    String name;
    double price;

    ExpensiveCars(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Car: " + name);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter car name: ");
        String name = sc.nextLine();

        System.out.print("Enter car price: ");
        double price = sc.nextDouble();

        ExpensiveCars car = new ExpensiveCars(name, price);

        System.out.println("\nCar Details:");
        car.display();

        sc.close();
    }
}