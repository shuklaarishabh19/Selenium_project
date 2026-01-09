package practice.pB.stream;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TestStream {
    public static void main(String[] args) {
        List<Employee> employeeList = Database.getEmployees();


//        Print all employee names
        employeeList.forEach(System.out::println);

//        Filter employees with salary > 60000
        employeeList
                .stream()
                .filter(e -> e.getSalary() > 60000);

//        Get a list of employee names in uppercase
        List<String> names = employeeList
                .stream()
                .map(e -> e.getName().toUpperCase())
                .collect(Collectors.toList());

//        Find the average age of employees
//        employeeList.stream().

//        Sort employees by age
        List<Employee> sortedByAge = employeeList.stream()
                .sorted((e1, e2) -> e2.getAge() - e1.getAge()).collect(Collectors.toList());
//        System.out.println(sortedByAge);

//        get max salary employee
        Optional<Employee> maxSalary = employeeList.stream().max(Comparator.comparingDouble(Employee::getSalary));

//        group based on department
        Map<String, List<String>> stringListMap = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())));
        System.out.println(stringListMap);
    }
}
