package Practice;

import java.util.*;


public class Main {

    static class Student {
        String name, id, dept;
        Student(String name, String id, String dept) {
            this.name = name; this.id = id; this.dept = dept;
        }
        @Override 
        public String toString() {
            return "Student{name='" + name + "', id='" + id + "', dept='" + dept + "'}";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> accepted = new ArrayList<>();
        HashSet<String> seenIds = new HashSet<>();
        ArrayList<String> duplicateIds = new ArrayList<>();
        Set<String> departments = new LinkedHashSet<>();

        int recordsRead = 0;

        // Each line: "name:id:dept"
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            recordsRead++;

            String[] parts = line.split(":");
            if (parts.length != 3) {
                System.out.println("Ignoring invalid record (wrong format): " + line);
                continue;
            }

            String name = parts[0].trim();
            String id   = parts[1].trim();
            String dept = parts[2].trim();

            if (name.isEmpty() || id.isEmpty() || dept.isEmpty()) {
                System.out.println("Ignoring invalid record (empty fields): " + line);
                continue;
            }

            if (seenIds.contains(id)) {
                duplicateIds.add(id);
                continue;
            }

            seenIds.add(id);
            accepted.add(new Student(name, id, dept));
            departments.add(dept);
        }

        System.out.println("Total records read: " + recordsRead);
        System.out.println("Accepted unique students: " + accepted.size());
        System.out.println("Duplicate IDs ignored: " + (duplicateIds.isEmpty() ? "[]" : duplicateIds));
        System.out.println("Unique departments: " + departments);
        System.out.println();

        System.out.println("Final roster (input order):");
        for (Student s : accepted) System.out.println(s);

        sc.close();
    }
}