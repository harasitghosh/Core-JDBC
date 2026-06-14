package com.jdbc;
import java.util.*;
public class MainApp {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	     StudentDAO dao = new StudentDAO();
	        while(true) {
	        	System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

	            System.out.println("1. Insert Student");
	            System.out.println("2. View All Students");
	            System.out.println("3. Update Student");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Exit");

	            System.out.print("Enter Choice: ");

	            int choice = sc.nextInt();

	            switch(choice) {
	            case 1:
	            	
                    Student s1 = new Student();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    s1.setName(sc.nextLine());
                    System.out.print("Enter Email: ");
                    s1.setEmail(sc.nextLine());
                    System.out.print("Enter Age: ");
                    s1.setAge(sc.nextInt());
                    dao.insertStudent(s1);
                    break;


                case 2:
                	
                    dao.getAllStudent();
                    break;


                case 3:
                	
                    Student s2 = new Student();
                    System.out.print("Enter ID: ");
                    s2.setId(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    s2.setName(sc.nextLine());
                    System.out.print("Enter New Email: ");
                    s2.setEmail(sc.nextLine());
                    System.out.print("Enter New Age: ");
                    s2.setAge(sc.nextInt());
                    dao.updateStudent(s2);
                    break;


                case 4:
                	
                    System.out.print("Enter ID to Delete: ");
                    int id = sc.nextInt();
                    dao.deleteStudent(id);
                    break;


                case 5:
                	
                    System.out.println("Application Closed");
                    System.exit(0);
                    break;


                default:

                    System.out.println("Invalid Choice");
	            }
	        }
	}
}
