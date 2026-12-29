import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Task 1: difference between largest and smallest
        int[] numbers = {7, 2, 9, -4, 15, 3};
        System.out.println("Difference: " + ArrayChallenges.difference(numbers));

        // Task 2: smallest and second smallest
        ArrayChallenges.printSmallestTwo(numbers);

        // Task 5: 10 employees (7 employees + 3 interns)
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Alice Johnson", "Engineering", "Backend Developer", 65000));
        employees.add(new Employee(2, "Bob Smith", "Engineering", "Tech Lead", 90000));
        employees.add(new Employee(3, "Carla Gomez", "HR", "HR Manager", 55000));
        employees.add(new Employee(4, "David Lee", "Finance", "Accountant", 48000));
        employees.add(new Employee(5, "Eva Martin", "Marketing", "Marketing Specialist", 52000));
        employees.add(new Employee(6, "Frank Moore", "Sales", "Sales Representative", 45000));
        employees.add(new Employee(7, "Grace Kim", "Engineering", "QA Engineer", 58000));
        employees.add(new Intern(8, "Henry Adams", "Engineering", 15000));
        employees.add(new Intern(9, "Isabel Torres", "Marketing", 18000));
        employees.add(new Intern(10, "Jack Wilson", "Finance", 20000));

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // Intern salary validation
        try {
            new Intern(11, "Too Rich", "Sales", 25000);
        } catch (IllegalArgumentException e) {
            System.out.println("Creation rejected: " + e.getMessage());
        }

        try {
            employees.get(7).setSalary(30000);
        } catch (IllegalArgumentException e) {
            System.out.println("Update rejected: " + e.getMessage());
        }
    }
}
