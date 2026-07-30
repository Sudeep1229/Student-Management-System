import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Login login = new Login();
        StudentDAO dao = new StudentDAO();
        System.out.println("====================================");

        System.out.println(" Student Management System ");
        System.out.println("====================================");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (login.login(username, password)) {

            System.out.println("\nLogin Successful!");

            while (true) {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        Student student = new Student();

                        System.out.print("Enter Name: ");
                        student.setName(sc.nextLine());

                        System.out.print("Enter Department: ");
                        student.setDepartment(sc.nextLine());

                        System.out.print("Enter Year: ");
                        student.setYear(sc.nextInt());
                        sc.nextLine();

                        System.out.print("Enter Email: ");
                        student.setEmail(sc.nextLine());

                        System.out.print("Enter Phone: ");
                        student.setPhone(sc.nextLine());

                        dao.addStudent(student);

                        break;

                    case 2:

                        dao.viewStudents();

                        break;

                    case 3:

                        Student updateStudent = new Student();

                        System.out.print("Enter Student ID: ");
                        updateStudent.setId(sc.nextInt());
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        updateStudent.setName(sc.nextLine());

                        System.out.print("Enter New Department: ");
                        updateStudent.setDepartment(sc.nextLine());

                        System.out.print("Enter New Year: ");
                        updateStudent.setYear(sc.nextInt());
                        sc.nextLine();

                        System.out.print("Enter New Email: ");
                        updateStudent.setEmail(sc.nextLine());

                        System.out.print("Enter New Phone: ");
                        updateStudent.setPhone(sc.nextLine());

                        dao.updateStudent(updateStudent);

                        break;

                    case 4:

                        System.out.print("Enter Student ID to Delete: ");
                        int id = sc.nextInt();

                        dao.deleteStudent(id);

                        break;

                    case 5:

                        System.out.println("Thank You!");

                        sc.close();

                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice!");

                }

            }

        } else {

            System.out.println("Invalid Username or Password!");

        }

    }

}