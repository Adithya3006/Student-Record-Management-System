import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
		private static ArrayList<Student> students  = new ArrayList<>();
		private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		boolean running = true;
		
		while(running) {
			System.out.println("\n --------------------------------");
			System.out.println("\n Student Record Management System");
			System.out.println("\n --------------------------------");
			System.out.println("1.Add the Student details");
			System.out.println("2.View All Student details");
			System.out.println("3.Update the Student");
			System.out.println("4.Delete the Student");
			System.out.println("5.Exit");
			
			System.out.println("Enter your Choice:");
			int choice = sc.nextInt();
			System.out.println();
			switch(choice) {
			case 1:
				addStudent();
				break;
			case 2:
				viewStudent();
				break;
			case 3:
				updateStudent();
				break;
			case 4:
				deleteStudent();
				break;
			case 5:
				running = false;
				System.out.println("Exiting System. GoodBye!");
				break;
			default:
				System.out.println("Invalid choice.PLease enter the choice of (1-5)");
			}
		}
	}

	private static void addStudent() {
		// TODO Auto-generated method stub
		System.out.println("Enter the Student ID:");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Student Name:");
		String Name = sc.nextLine();
		System.out.println("Enter the Student marks:");
		double marks =sc.nextDouble();
		sc.nextLine();
		
		students.add(new Student(id,Name,marks));
		System.out.println("Student added Succesfully");
	}

	private static void viewStudent() {
		// TODO Auto-generated method stub
		
		if(students.isEmpty()) {
			System.out.println("No Records Exists");
		}
		
		System.out.println("Student Records");
		
		for (Student student : students) {
			System.out.println(student);
		}
		
	}

	private static void updateStudent() {
		// TODO Auto-generated method stub
		System.out.println("Enter Student ID to update records:");
		int id = sc.nextInt();
		boolean found = false;
		for (Student s : students) {
			if(s.getID() == id) {
				found = true;
				sc.nextLine();
				System.out.println("Enter the new Name:");
				String Name = sc.nextLine();
				System.out.println("Enter the new Marks:");
				double marks = sc.nextDouble();
				
				s.setName(Name);
				s.setMarks(marks);
				System.out.println("Student updated Sucessfully!");
				break;
			}
		}
		if(!found) {
			System.out.println("Student with "+id+" Not Found");
		}	
	}

	private static void deleteStudent() {
		// TODO Auto-generated method stub
		System.out.println("Enter Student ID for Delete Records:");
		int id = sc.nextInt();
		boolean found = false;
		for (Student s: students) {
			found = true;
			if(s.getID()==id) {
				students.remove(s);
				System.out.println("Records deleted");
				break;
			}
		}
		if(!found) {
			System.out.println("Student with "+id+" is Not Found");
		}
	
	}
}

