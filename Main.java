import java.util.*;

class Student {
    int id;
    String name;
    boolean attendance;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.attendance = false;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== ATTENDANCE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance");
            System.out.println("4. Search Student");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Attendance Summary");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    students.add(new Student(id, name));
                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == sid) {
                            s.attendance = true;
                            found = true;
                            System.out.println("Attendance Marked Present!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 3:
                    System.out.println("\n----- Attendance Report -----");

                    if (students.isEmpty()) {
                        System.out.println("No Students Available!");
                    } else {
                        for (Student s : students) {
                            System.out.println(
                                    "ID: " + s.id +
                                    " | Name: " + s.name +
                                    " | Status: " +
                                    (s.attendance ? "Present" : "Absent"));
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    found = false;

                    for (Student s : students) {
                        if (s.id == searchId) {
                            System.out.println("Student Found");
                            System.out.println("ID: " + s.id);
                            System.out.println("Name: " + s.name);
                            System.out.println("Attendance: "
                                    + (s.attendance ? "Present" : "Absent"));
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Student ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    found = false;

                    for (Student s : students) {
                        if (s.id == updateId) {
                            System.out.print("Enter New Name: ");
                            s.name = sc.nextLine();
                            found = true;
                            System.out.println("Student Updated Successfully!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    found = false;

                    Iterator<Student> iterator = students.iterator();

                    while (iterator.hasNext()) {
                        Student s = iterator.next();

                        if (s.id == deleteId) {
                            iterator.remove();
                            found = true;
                            System.out.println("Student Deleted Successfully!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 7:
                    int total = students.size();
                    int present = 0;

                    for (Student s : students) {
                        if (s.attendance) {
                            present++;
                        }
                    }

                    int absent = total - present;

                    System.out.println("\n===== Attendance Summary =====");
                    System.out.println("Total Students : " + total);
                    System.out.println("Present Students : " + present);
                    System.out.println("Absent Students : " + absent);
                    break;

                case 8:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
