public class Employee {

    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void increaseSalary(double percent) {
        this.salary = this.salary + (this.salary * (percent / 100));
    }

    public void getSalary() {
        System.out.println(salary);
    }
}
