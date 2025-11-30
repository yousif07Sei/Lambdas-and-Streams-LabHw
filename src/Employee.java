import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class Employee {
    static AtomicInteger IDGenerator = new AtomicInteger(0);
    private int id = IDGenerator.incrementAndGet();
    private String name;
    private LocalDate hireDate;
    private Double salary;
    private final String gender;

    public Employee() {

        this.name = "Unknown";
        this.hireDate = LocalDate.now(); // Example: Set to current date
        this.salary = 0.0;
        this.gender = "N/A";
    }

    public Employee(String name, LocalDate hireDate, Double salary, String gender) {
        this.name = name;
        this.hireDate = hireDate;
        this.salary = salary;
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public Double getSalary() {
        return salary;
    }
    public String getGender(){
        return  gender;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", hireDate=" + hireDate +
                ", salary=" + salary +
                ", gender=" + gender +
                '}';
    }
}
