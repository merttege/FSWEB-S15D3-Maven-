package org.example;


import org.example.entity.Employee;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        LinkedList<Employee> employees = new LinkedList<>();
        employees.add(new Employee(1, "Ali", "Yılmaz"));
        employees.add(new Employee(2, "Ayşe", "Demir"));
        employees.add(new Employee(3, "Mehmet", "Kaya"));
        employees.add(new Employee(1, "Ali", "Yılmaz"));
    }

    public static List<Employee> findDuplicates(List<Employee> employees){
        List<Employee> duplicates = new LinkedList<>();
        Map<Integer, Employee> employeeMap = new HashMap<>();
        for (Employee employee : employees){
            if (employee == null){
                continue;
            }
            if (employeeMap.containsKey(employee.getId())){
                duplicates.add(employee);
            }else {
                employeeMap.put(employee.getId(), employee);
            }
        }
        return duplicates;
    }

    public static Map<Integer, Employee> findUniques(List<Employee> employees) {
        Map<Integer, Employee> uniqueEmployees = new HashMap<>();
        for (Employee employee : employees) {
            if (employee == null){
                continue;
            }
            if (!uniqueEmployees.containsKey(employee.getId())) {
                uniqueEmployees.put(employee.getId(), employee);
            }
        }
        return uniqueEmployees;
    }
    public static List<Employee> removeDuplicates (List < Employee > employees) {
        List<Employee> uniqueEmployees = new LinkedList<>();
        for (Employee employee : employees) {
            if(employee == null) {
                continue;
            }
            int count = 0;
            for (Employee other : employees) {
                if(other == null){
                    continue;
                }
                if (employee.getId() == other.getId()) {
                    count++;
                }
            }
            if (count == 1) {
                uniqueEmployees.add(employee);
            }
        }
        return uniqueEmployees;
    }
}