public class Employee {
    private int id;
    private String name;
    private String department;
    private String position;
    private double salary;

    public Employee(int id, String name, String department, String position, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        setSalary(salary);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = salary;
    }

    /** Raises the salary by the given percentage. */
    public void giveRaise(double percentage) {
        setSalary(salary * (1 + percentage / 100));
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [id=" + id
                + ", name=" + name
                + ", department=" + department
                + ", position=" + position
                + ", salary=" + salary + "]";
    }
}
