package LabTasks;

import java.io.*;
import java.util.*;

    class EmployeeManager {
        public static void main(String[] args) {
            String filePath = "src/LabTasks/employees.txt";
            List<String> employees = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    employees.add(line.trim());
                }
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }

            // Task 1 (c) print size
            System.out.println("Task 1 — total employees read (including duplicates): " + employees.size());
            System.out.println();

            // Task 1 (d) print contents in three ways:
            System.out.println("Number of employees using standard for loop: " + employees.size());
            for (int i = 0; i < employees.size(); i++) {
                System.out.println(employees.get(i));
            }
            System.out.println();

            System.out.println("Number of employees using for each loop: " + employees.size());
            for (String employee : employees) {
                System.out.println(employee);
            }
            System.out.println();

            System.out.println("Number of employees using Iterator: " + employees.size());
            Iterator<String> iterator = employees.iterator();
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
            System.out.println();

            // Task 2
            HashSet<String> employees3 = new HashSet<String>();

            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    employees3.add(line.trim());
                }
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }
            System.out.println("number of employees using HashSet: " + employees3.size());
            System.out.println(employees3);
            System.out.println();
            System.out.println("HashSet contains 'Jane Doe': " + employees3.contains("Jane Doe"));
            System.out.println();

            // Task 3
            Set<String> employees2 = new TreeSet<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    employees2.add(line.trim());
                }
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }
                System.out.println("Employees using TreeSet (sorted, no duplicates):");
                System.out.println(employees2);
            System.out.println();

            //Task 4
            List<String> sortedWithDuplicates = new ArrayList<>(employees);
            System.out.println("\nArrayList sorted A → Z (duplicates kept):");
            Collections.sort(sortedWithDuplicates);
            System.out.println(sortedWithDuplicates);

            System.out.println("\nArrayList sorted Z → A (duplicates kept):");
            Collections.sort(sortedWithDuplicates, Collections.reverseOrder());
            System.out.println(sortedWithDuplicates);
        }
    }
