package com.masai;

import java.util.*;
import java.util.stream.Collectors;
import java.text.NumberFormat;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 60000),
                new Employee(2, "Bob", "Finance", 45000),
                new Employee(3, "Charlie", "IT", 70000),
                new Employee(4, "David", "HR", 40000),
                new Employee(5, "Eva", "Finance", 80000)
        );

        // helper to join names with ", "
        java.util.function.Function<List<Employee>, String> joinNames =
                list -> list.stream().map(Employee::getName).collect(Collectors.joining(", "));

        // 1) Filter (salary > 50000)
        String filtered = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .map(Employee::getName)
                .collect(Collectors.joining(", "));
        System.out.println("Employees with salary > 50000 -> " + filtered);

        // 2) Map to uppercase names
        String upper = employees.stream()
                .map(e -> e.getName().toUpperCase())
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Names in uppercase -> " + upper);

        // 3) Group by department
        List<String> deptOrder = Arrays.asList("IT", "Finance", "HR");
        Map<String, List<Employee>> grouped = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        String groupedPretty = deptOrder.stream()
                .filter(grouped::containsKey)
                .map(d -> d + "=[" +
                        grouped.get(d).stream().map(Employee::getName).collect(Collectors.joining(", ")) +
                        "]")
                .collect(Collectors.joining(", ", "{", "}"));
        System.out.println("Grouped by department -> " + groupedPretty);

        // 4) Sort by salary (descending)
        String sortedBySalary = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .map(Employee::getName)
                .collect(Collectors.joining(", "));
        System.out.println("Sorted by salary -> " + sortedBySalary);

        // 5) Average salary
        double avg = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
        NumberFormat nf = NumberFormat.getIntegerInstance(Locale.US);
        System.out.println("Average salary -> " + nf.format(Math.round(avg)));

        // 6) Optional (first employee safely)
        employees.stream().findFirst().ifPresent(e ->
                System.out.println("First employee (Optional) -> " + e.getName()));

        // 7) Custom functional interface + lambda
        BonusCalculator bonus = s -> s * 1.10;
        System.out.println("Bonus salaries printed -> with 10% added");
        employees.forEach(e ->
                System.out.println(e.getName() + " -> " + bonus.calculate(e.getSalary())));
    }
}
