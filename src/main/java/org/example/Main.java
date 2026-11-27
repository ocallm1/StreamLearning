package org.example;/*
 * Click `Run` to execute the snippet below!
 */

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.Comparator.comparingDouble;
import static java.util.stream.Collectors.*;

/*
 * To execute Java, please define "static void main" on a class
 * named Solution.
 *
map
filter
groupingBy
flatMap
collect
sorting
top N
aggregations

and only 20% on algorithm puzzles.
Many senior Java interviews end up being:
"Here's some business data. Aggregate it, group it, transform it and explain your design."
which is exactly where Streams shine.
 */

class Solution {
    private List<Employee> employees = List.of(
            new Employee("1", "IT", "John", 70000),
            new Employee("2", "IT", "Sarah", 80000),
            new Employee("3", "HR", "Mary", 60000),
            new Employee("4", "Finance", "Tom", 90000),
            new Employee("5", "IT", "Mark", 75000)
    );

    private List<Order> orders = List.of(
            new Order("C001", 120.00),
            new Order("C002", 75.00),
            new Order("C001", 50.00),
            new Order("C003", 200.00),
            new Order("C004", 90.00),
            new Order("C002", 80.00),
            new Order("C005", 35.00)
    );

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Filter employees to show only those earning above the salary threshold.
        List<Employee> result = solution.employees.stream().filter(e -> e.salary() > 75000).toList();
        System.out.println("[1/12] Employees earning more than 75,000: " + result);

        // Extract employee names into a separate list.
        List<String> names = solution.employees.stream().map(e->e.name()).toList();
        System.out.println("[2/12] Names of all employees: " + names);

        // Group employees by department.
        Map<String, List<Employee>> groupedByDepartment =
                solution.employees.stream().collect(groupingBy(Employee::department));
        System.out.println("[3/12] Employees grouped by department: " + groupedByDepartment);

        // Count employees in each department.
        Map<String, Long> countByDepartment =
                solution.employees.stream().collect(groupingBy(Employee::department, counting()));
        System.out.println("[4/12] Employee count by department: " + countByDepartment);

        // Calculate the total salary for each department.
        Map<String, Double> totalSalaryByDepartment =
                solution.employees.stream().collect(groupingBy(Employee::department, summingDouble(Employee::salary)));
        System.out.println("[5/12] Total salary by department: " + totalSalaryByDepartment);

        // Highest Salary overall
        Optional<Employee> highestSalaryEmployee =
                solution.employees.stream().max(comparingDouble(Employee::salary));
        System.out.println("[6/12] Highest-paid employee: " + highestSalaryEmployee);

        // Top 3 employees with highest salary
        List<Employee> top3HighestSalaryEmployees =
                solution.employees.stream().sorted(comparingDouble(Employee::salary).reversed()).limit(3).toList();
        System.out.println("[7/12] Three highest-paid employees: " + top3HighestSalaryEmployees);

        // Duplicate Detection
        List<String> ids = List.of(
                "A","B","C","A","D","B");
        Set<String> seen = new HashSet<>();
        // The set keeps only unique IDs; add returns false for repeats, so the filter keeps duplicates.
        List<String> duplicates =
                ids.stream()
                        .filter(id -> !seen.add(id))
                        .distinct()
                        .toList();
        System.out.println("[8/12] IDs that appear more than once: " + duplicates);

        // Flatten a list of lists into a single list
        List<List<String>> values =
                List.of(
                        List.of("A", "B"),
                        List.of("C", "D"));

        List<String> result1 =
                values.stream()
                        .flatMap(List::stream)
                        .toList();
        System.out.println("[9/12] Flattened list of values: " + result1);

        // Total order spend per customer
        Map<String, Double> spendPerCustomer =
                solution.orders.stream()
                        .collect(groupingBy(
                                Order::customerId,
                                summingDouble(Order::amount)));
        System.out.println("[10/12] Total order spend for each customer: " + spendPerCustomer);

        // Reverse the default ascending order so the highest spenders come first before limiting to 3.
        // Top 3 customers by total spend
        List<String> topCustomers =
                spendPerCustomer.entrySet()
                        .stream()
                        .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                        .limit(3)
                        .map(Map.Entry::getKey)
                        .toList();
        System.out.println("[11/12] Three customers with the highest total spend: " + topCustomers);

        // Transform customer totals into summaries and assign a spending segment
        List<CustomerSummary> customerSummaries =
                spendPerCustomer.entrySet()
                        .stream()
                        .map(entry -> new CustomerSummary(
                                entry.getKey(),
                                entry.getValue(),
                                entry.getValue() >= 150 ? "VIP" : "STANDARD"))
                        .sorted(comparingDouble(CustomerSummary::totalSpend).reversed())
                        .toList();
        System.out.println("[12/12] Customer spending totals and segments, highest spend first: " + customerSummaries);
    }
}
