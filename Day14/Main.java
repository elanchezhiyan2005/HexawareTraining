class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " " + name;
    }
}

class Product {
    int id;
    String name;

    Product(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Product))
            return false;

        Product p = (Product) obj;
        return this.id == p.id && this.name.equals(p.name);
    }
}

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        return 31 * id + name.hashCode();
    }
}

class Customer {
    int id;
    String city;

    Customer(int id, String city) {
        this.id = id;
        this.city = city;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Customer))
            return false;

        Customer c = (Customer) obj;
        return this.id == c.id && this.city.equals(c.city);
    }

    public int hashCode() {
        return 31 * id + city.hashCode();
    }
}

class Movie {
    int id;
    String name;
    double price;

    Movie(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return id + " " + name + " " + price;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Movie))
            return false;

        Movie m = (Movie) obj;
        return this.id == m.id && this.name.equals(m.name)
                && this.price == m.price;
    }

    public int hashCode() {
        return 31 * id + name.hashCode() + Double.hashCode(price);
    }
}
public class Main
{
    public static void main(String[] args)
    {
         Student s1 = new Student(101, "Arun");
        System.out.println(s1);

         Product p1 = new Product(1, "Laptop");
        Product p2 = new Product(1, "Laptop");
        System.out.println("Products equal: " + p1.equals(p2));

        Employee e1 = new Employee(101, "Arun");
        System.out.println("Employee HashCode: " + e1.hashCode());

        Customer c1 = new Customer(1, "Chennai");
        Customer c2 = new Customer(1, "Chennai");
        System.out.println("Customers equal: " + c1.equals(c2));
        System.out.println("Customer HashCode: " + c1.hashCode());

        Movie m1 = new Movie(1, "Leo", 200);
        Movie m2 = new Movie(1, "Leo", 200);

        System.out.println(m1);
        System.out.println("Movies equal: " + m1.equals(m2));
        System.out.println("Movie HashCode: " + m1.hashCode());
    }
}


