//1. Print sorted using comparable

// import java.util.*;

// class Student implements Comparable<Student> {
//     int rollNo;
//     String name;
//     int marks;

//     Student(int rollNo, String name, int marks) {
//         this.rollNo = rollNo;
//         this.name = name;
//         this.marks = marks;
//     }

//     // Define natural sorting order
//     public int compareTo(Student s) {
//         return this.marks - s.marks;
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Student> students = new ArrayList<>();

//         students.add(new Student(1, "Aman", 85));
//         students.add(new Student(2, "Rahul", 70));
//         students.add(new Student(3, "Karan", 95));
//         students.add(new Student(4, "Simran", 60));

//         // Sort students using Comparable
//         Collections.sort(students);

//         // Display sorted students
//         for (Student s : students) {
//             System.out.println(
//                 s.rollNo + " " + s.name + " " + s.marks
//             );
//         }
//     }
// }

// 

// import java.util.*;

// class Student implements Comparable<Student> {

//     String name;
//     int marks;

//     Student(String name, int marks) {
//         this.name = name;
//         this.marks = marks;
//     }

//     // Define natural sorting order
//     public int compareTo(Student s) {
//         return this.marks - s.marks;
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Student> students = new ArrayList<>();

//         students.add(new Student("Aman", 85));
//         students.add(new Student("Rahul", 70));
//         students.add(new Student("Karan", 95));
//         students.add(new Student("Simran", 60));

//         // Sort using Comparable
//         Collections.sort(students);

//         // Display sorted students
//         for (Student s : students) {
//             System.out.println(s.name + " : " + s.marks);
//         }
//     }
// }

//3 Sort team memebers by the age

// import java.util.*;

// class Player implements Comparable<Player> {

//     String name;
//     int age;
//     String teamName;

//     Player(String name, int age, String teamName) {
//         this.name = name;
//         this.age = age;
//         this.teamName = teamName;
//     }

//     // Sort players by age in descending order
//     public int compareTo(Player p) {
//         return p.age - this.age;
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Player> players = new ArrayList<>();

//         players.add(new Player("Virat", 37, "RCB"));
//         players.add(new Player("Rohit", 39, "MI"));
//         players.add(new Player("Gill", 26, "GT"));
//         players.add(new Player("Dhoni", 45, "CSK"));

//         // Sort using Comparable
//         Collections.sort(players);

//         // Display players
//         for (Player p : players) {
//             System.out.println(
//                 p.name + " | " + p.age + " | " + p.teamName
//             );
//         }
//     }
// }

// Comparator

// import java.util.*;

// class Employee {
//     int id;
//     String name;
//     int salary;

//     Employee(int id, String name, int salary) {
//         this.id = id;
//         this.name = name;
//         this.salary = salary;
//     }
// }

// // Comparator 1: Ascending Salary
// class SortBySalaryAsc implements Comparator<Employee> {

//     public int compare(Employee e1, Employee e2) {
//         return Integer.compare(e1.salary, e2.salary);
//     }
// }

// // Comparator 2: Descending Salary
// class SortBySalaryDesc implements Comparator<Employee> {

//     public int compare(Employee e1, Employee e2) {
//         return Integer.compare(e2.salary, e1.salary);
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Employee> employees = new ArrayList<>();

//         employees.add(new Employee(1, "Aman", 50000));
//         employees.add(new Employee(2, "Rahul", 30000));
//         employees.add(new Employee(3, "Karan", 70000));
//         employees.add(new Employee(4, "Simran", 40000));

//         // Ascending order
//         Collections.sort(employees, new SortBySalaryAsc());

//         System.out.println("Salary in Ascending Order:");

//         for (Employee e : employees) {
//             System.out.println(
//                 e.id + " " + e.name + " " + e.salary
//             );
//         }

//         // Descending order
//         Collections.sort(employees, new SortBySalaryDesc());

//         System.out.println("\nSalary in Descending Order:");

//         for (Employee e : employees) {
//             System.out.println(
//                 e.id + " " + e.name + " " + e.salary
//             );
//         }
//     }
// }

// Sort books

// import java.util.*;

// class Book {
//     String title;
//     String author;
//     float price;

//     Book(String title, String author, float price) {
//         this.title = title;
//         this.author = author;
//         this.price = price;
//     }
// }

// // Sort alphabetically by title
// class SortByTitle implements Comparator<Book> {
//     public int compare(Book b1, Book b2) {
//         return b1.title.compareTo(b2.title);
//     }
// }

// // Sort by price in ascending order
// class SortByPrice implements Comparator<Book> {
//     public int compare(Book b1, Book b2) {
//         return Float.compare(b1.price, b2.price);
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Book> books = new ArrayList<>();

//         books.add(new Book("Java", "James", 450.50f));
//         books.add(new Book("Python", "Guido", 300.00f));
//         books.add(new Book("C++", "Bjarne", 550.75f));

//         // Sort by title
//         Collections.sort(books, new SortByTitle());

//         System.out.println("Sorted by Title:");

//         for (Book b : books) {
//             System.out.println(b.title + " " + b.price);
//         }

//         // Sort by price
//         Collections.sort(books, new SortByPrice());

//         System.out.println("\nSorted by Price:");

//         for (Book b : books) {
//             System.out.println(b.title + " " + b.price);
//         }
//     }
// }

// Sort players

// import java.util.*;

// class Player {
//     String name;
//     int age;
//     String teamName;

//     Player(String name, int age, String teamName) {
//         this.name = name;
//         this.age = age;
//         this.teamName = teamName;
//     }

//     public String toString() {
//         return name + " | " + age + " | " + teamName;
//     }
// }

// // Sort players by age in descending order
// class SortByAge implements Comparator<Player> {
//     public int compare(Player p1, Player p2) {
//         return Integer.compare(p2.age, p1.age);
//     }
// }

// // Sort players alphabetically by name
// class SortByName implements Comparator<Player> {
//     public int compare(Player p1, Player p2) {
//         return p1.name.compareTo(p2.name);
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Player> players = new ArrayList<>();

//         players.add(new Player("Rahul", 22, "India"));
//         players.add(new Player("Aman", 25, "Australia"));
//         players.add(new Player("Priya", 20, "India"));
//         players.add(new Player("Neha", 24, "England"));

//         // Sort by age (Descending)
//         Collections.sort(players, new SortByAge());

//         System.out.println("Sorted by Age (Descending):");
//         for (Player p : players) {
//             System.out.println(p);
//         }

//         // Sort by name (Ascending)
//         Collections.sort(players, new SortByName());

//         System.out.println("\nSorted by Name (A to Z):");
//         for (Player p : players) {
//             System.out.println(p);
//         }
//     }
// }

// Sort Employees(2)

// import java.util.*;

// class Employee {
//     int id;
//     String name;
//     int salary;
//     String department;

//     Employee(int id, String name, int salary, String department) {
//         this.id = id;
//         this.name = name;
//         this.salary = salary;
//         this.department = department;
//     }

//     public String toString() {
//         return id + " | " + name + " | " + salary + " | " + department;
//     }
// }

// // Sort by salary in descending order
// // If salary is equal, sort by name (A to Z)
// class SortBySalary implements Comparator<Employee> {
//     public int compare(Employee e1, Employee e2) {

//         if (e1.salary == e2.salary) {
//             return e1.name.compareTo(e2.name);
//         }

//         return Integer.compare(e2.salary, e1.salary);
//     }
// }

// // Sort by name alphabetically
// class SortByName implements Comparator<Employee> {
//     public int compare(Employee e1, Employee e2) {
//         return e1.name.compareTo(e2.name);
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Employee> employees = new ArrayList<>();

//         employees.add(new Employee(1, "Rahul", 50000, "IT"));
//         employees.add(new Employee(2, "Aman", 60000, "HR"));
//         employees.add(new Employee(3, "Priya", 50000, "Finance"));
//         employees.add(new Employee(4, "Neha", 70000, "IT"));
//         employees.add(new Employee(5, "Karan", 60000, "HR"));

//         // Sorting by salary
//         Collections.sort(employees, new SortBySalary());

//         System.out.println("Sorted by Salary (Descending):");

//         for (Employee e : employees) {
//             System.out.println(e);
//         }

//         // Sorting by name
//         Collections.sort(employees, new SortByName());

//         System.out.println("\nSorted by Name (A to Z):");

//         for (Employee e : employees) {
//             System.out.println(e);
//         }
//     }
// }

//Sort students

// import java.util.*;

// class Student {
//     String name;
//     int age;
//     int marks;

//     Student(String name, int age, int marks) {
//         this.name = name;
//         this.age = age;
//         this.marks = marks;
//     }

//     public String toString() {
//         return name + " | " + age + " | " + marks;
//     }
// }

// class SortByMarks implements Comparator<Student> {

//     public int compare(Student s1, Student s2) {

//         // Condition 1: Higher marks first
//         if (s1.marks != s2.marks) {
//             return Integer.compare(s2.marks, s1.marks);
//         }

//         // Condition 2: Younger student first
//         if (s1.age != s2.age) {
//             return Integer.compare(s1.age, s2.age);
//         }

//         // Condition 3: Alphabetical order by name
//         return s1.name.compareTo(s2.name);
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Student> students = new ArrayList<>();

//         students.add(new Student("Rahul", 20, 85));
//         students.add(new Student("Aman", 19, 90));
//         students.add(new Student("Priya", 18, 85));
//         students.add(new Student("Neha", 19, 90));
//         students.add(new Student("Karan", 18, 85));

//         Collections.sort(students, new SortByMarks());

//         System.out.println("Students sorted by marks, age and name:");

//         for (Student s : students) {
//             System.out.println(s);
//         }
//     }
// }

// Sort products
// import java.util.*;

// class Products {
//     int productId;
//     String productName;
//     int price;
//     int rating;
//     int stock;

//     Products(int productId, String productName, int price, int rating, int stock) {
//         this.productId = productId;
//         this.productName = productName;
//         this.price = price;
//         this.rating = rating;
//         this.stock = stock;
//     }

//     public String toString() {
//         return productId + " | " + productName + " | " 
//                + price + " | " + rating + " | " + stock;
//     }
// }

// class SortProducts implements Comparator<Products> {

//     public int compare(Products p1, Products p2) {

//         // 1. Higher rating first
//         if (p1.rating != p2.rating) {
//             return Integer.compare(p2.rating, p1.rating);
//         }

//         // 2. Lower price first
//         if (p1.price != p2.price) {
//             return Integer.compare(p1.price, p2.price);
//         }

//         // 3. Higher stock first
//         if (p1.stock != p2.stock) {
//             return Integer.compare(p2.stock, p1.stock);
//         }

//         // 4. Alphabetical order by product name
//         return p1.productName.compareTo(p2.productName);
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ArrayList<Products> products = new ArrayList<>();

//         products.add(new Products(1, "Laptop", 50000, 4, 10));
//         products.add(new Products(2, "Mouse", 500, 4, 50));
//         products.add(new Products(3, "Keyboard", 1000, 5, 20));
//         products.add(new Products(4, "Monitor", 10000, 4, 30));
//         products.add(new Products(5, "Speaker", 500, 4, 50));

//         Collections.sort(products, new SortProducts());

//         System.out.println("Products sorted by multiple conditions:");

//         for (Products p : products) {
//             System.out.println(p);
//         }
//     }
// }

