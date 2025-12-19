package Assign;


 public abstract class Employee {

     private int id;
     private String name;
     private double baseSalary;

     // BONUS: count how many employees created
     public static int employeeCount = 0;

     // Constructor
     public Employee(int id, String name, double baseSalary) {
         this.id = id;
         this.name = name;
         this.baseSalary = baseSalary;
         employeeCount++;
     }

     // Getters and Setters
     public int getId() { return id; }
     public void setId(int id) { this.id = id; }

     public String getName() { return name; }
     public void setName(String name) { this.name = name; }

     public double getBaseSalary() { return baseSalary; }
     public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

     // Abstract Method
     public abstract double calculateSalary();

     // Concrete Method
     public void displayInfo() {
         System.out.println("ID: " + id);
         System.out.println("Name: " + name);
         System.out.println("Base Salary: " + baseSalary);
     }
 }










