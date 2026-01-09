package practice.pB.stream;

import java.util.Arrays;
import java.util.List;

public class Database {

    public static List<Employee> getEmployees() {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "HR", 55000, 25),
                new Employee(2, "Bob", "IT", 75000, 30),
                new Employee(3, "Charlie", "IT", 88000, 28),
                new Employee(4, "David", "Finance", 62000, 35),
                new Employee(5, "Eve", "HR", 45000, 22),
                new Employee(6, "Frank", "Marketing", 58000, 29),
                new Employee(7, "Grace", "IT", 92000, 32),
                new Employee(8, "Hank", "Finance", 67000, 41),
                new Employee(9, "Ivy", "Marketing", 51000, 26),
                new Employee(10, "Jack", "HR", 49000, 27),
                new Employee(11, "Karen", "IT", 83000, 34),
                new Employee(12, "Leo", "Finance", 71000, 39),
                new Employee(13, "Mona", "IT", 89000, 31),
                new Employee(14, "Nina", "Marketing", 54000, 24),
                new Employee(15, "Oscar", "HR", 47000, 23)
        );


        return employees;
    }


    public static List<Product> getProducts() {
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1000.0, true),
                new Product("Phone", "Electronics", 500.0, false),
                new Product("T-shirt", "Clothing", 30.0, true),
                new Product("Jeans", "Clothing", 60.0, true),
                new Product("Blender", "Kitchen", 80.0, false),
                new Product("Headphones", "Electronics", 150.0, true),
                new Product("Microwave", "Kitchen", 200.0, true),
                new Product("Sneakers", "Footwear", 90.0, true),
                new Product("Sandals", "Footwear", 40.0, false),
                new Product("Smartwatch", "Electronics", 250.0, true),
                new Product("Toaster", "Kitchen", 50.0, true),
                new Product("Jacket", "Clothing", 120.0, false),
                new Product("Socks", "Clothing", 10.0, true),
                new Product("Refrigerator", "Appliances", 800.0, true),
                new Product("Mixer Grinder", "Kitchen", 150.0, false)
        );

        return products;
    }


}
