import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Main obj = new Main();
        printList(employees);
        obj.getEmployeesOver50k();
        obj.getEmployeeNamesHiredAfter2012();
        obj.getMaxSalary();
        obj.getMinSalary();
        obj.getAverageSalaries();
        obj.getMaximumPaidEmployee();









    }

    private static List<Employee> employees = Arrays.asList(
            new Employee("Bezos, Jeff", LocalDate.of(2004, 4, 2), 68_109.00, "Male"),
            new Employee("Sheryl Sandberg", LocalDate.of(2014, 7, 1), 87_846.00, "Female"),
            new Employee("Buffet, Warren", LocalDate.of(2011, 7, 23), 95_035.00, "Male"),
            new Employee("Susan Wojcick", LocalDate.of(2015, 6, 1), 37_210.00, "Female"),
            new Employee("Zuckerberg, Mark", LocalDate.of(2016, 5, 12), 48_450.00, "Male"),
            new Employee("Brin, Sergey", LocalDate.of(2016, 8, 5), 74_416.00, "Male")
    );

    private static  <E> void printList(List<E> list) {
        // TODO Print out all the elements in the supplied list:
        list.forEach(System.out::println);

    }

    public void getEmployeesOver50k() {
        // TODO Print a list of all employees that earn $50,000 or more
        List<Employee> employeesOVer50k = employees.stream().filter(employee -> employee.getSalary() > 50000).toList();
        System.out.println(employeesOVer50k);
    }

    public  void getEmployeeNamesHiredAfter2012() {
        // TODO Print a list of the names (not the Employee instances) of all employees who were hired on or after Jan. 1, 2012:
        // HINT: look it up for "LocalDate.of"
        LocalDate date= LocalDate.of(2012,1,1);
        List<String> eployName = employees.stream().filter(emp-> emp.getHireDate().isAfter(date)).map(Employee::getName).toList();

        System.out.println(eployName);
    }




    public void getMaxSalary() {
        // TODO Print the maximum salary of all employees...
        List<Employee> maxSalaryEmployee = employees.stream().max(Comparator.comparing(Employee::getSalary)).stream().toList();
        double max = employees.stream().map(Employee::getSalary).max(Double::compareTo).orElse(0.0);
        System.out.println("Max:" + max);

    }

    public void getMinSalary() {
        // TODO Print the minimum salary of all employees...
        List<Employee> minSalaryEmployee = employees.stream().min(Comparator.comparing(Employee::getSalary)).stream().toList();
        double min =  employees.stream().map(Employee::getSalary).min(Double::compareTo).orElse(0.0);
        System.out.println("Min:" + min);
    }

    public void getAverageSalaries() {
        // TODO print the average salary of all Female and Male employees:

        double averageFemale =employees.stream()
                .filter(employee -> employee.getGender().charAt(0) == 'F')
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        double averageMale = employees.stream()
                .filter(employee -> employee.getGender().charAt(0) == 'M')
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        System.out.println("Averages: Female:" + averageFemale);
        System.out.println("Averages: Male:" + averageMale);
    }

    public void getMaximumPaidEmployee() {
        // TODO use the reduce() operation to find the Employee instance of the employees list with the highest salary:
        double highest = employees.stream()
                .reduce((employee, employee2) -> employee.getSalary() > employee2.getSalary() ? employee:employee2  )
                .map(Employee::getSalary).orElse(0.0);
         System.out.println(highest);
    }

}
