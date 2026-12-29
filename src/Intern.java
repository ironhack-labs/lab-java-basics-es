public class Intern extends Employee {
    public static final double MAX_SALARY = 20000;

    public Intern(int id, String name, String department, double salary) {
        super(id, name, department, "Intern", salary);
    }

    /**
     * Validates the salary limit for interns. The Employee constructor also
     * calls this method, so the check applies on creation and on every update.
     */
    @Override
    public void setSalary(double salary) {
        if (salary > MAX_SALARY) {
            throw new IllegalArgumentException(
                    "An intern's salary cannot exceed " + MAX_SALARY + " (received " + salary + ")");
        }
        super.setSalary(salary);
    }
}
