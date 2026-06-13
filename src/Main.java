
import java.util.Scanner;

class Main{

    static void main() {
        Scanner sc=new Scanner(System.in);
        while(true) {
            System.out.println("Welcome to Student Management System");
            System.out.println("Choose 1 for Add Student");
            System.out.println("Choose 2 for Delete student");
            System.out.println("Choose 3 for update Marks");
            System.out.println("Choose 4 for show the student");
            System.out.println("Choose 5 for exit");
            int choice=sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter name");
                    String name=sc.nextLine();
                    System.out.println("Enter roll number");
                    int roll=sc.nextInt();
                    System.out.println("Enter Gender");
                    String gender=sc.next();
                    System.out.println("Enter Marks");
                    double marks=sc.nextDouble();

                    Database.AddStudent(name,roll,gender,marks);
                    break;

                case 2:
                    System.out.println("Enter the id of student");
                    int id=sc.nextInt();
                    Database.DeleteStudent(id);
                    break;

                case 3:
                    System.out.println("Enter marks of student");
                    double mark=sc.nextDouble();
                    System.out.println("Eneter id of student");
                    int ids= sc.nextInt();
                    Database.UpdateStudent(ids,mark);
                    break;

                case 4:
                    System.out.println("--------------------------------");
                    Database.ShowStudent();
                    System.out.println("-------------------------------");
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Thank you for use Student Management System");

                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
                    System.out.println("Choose correct choice");


            }

        }



    }
}