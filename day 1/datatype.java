import java.util.Scanner;

class  Datatype
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a : ");
		int a = sc.nextInt();
		System.out.println("Enter b :");
		int b = sc.nextInt();

		 System.out.println("Sum : "+(a+b));
		// System.out.print("Enter Name:");

// 		String name = sc.nextLine();
// 		System.out.println("Enter age : ");
// 		int age = sc.nextInt();
// 		System .out.println("CGPA:");
// 		float cgpa = sc.nextFloat();
// 		System.out.println("Grade");
// 		String grade = sc.next();
// 		System.out.println("student Details");
// 		System.out.println("Name : "+name+"\nAge : "+age+"\nCGPA:"+cgpa+"\nGrade : "+grade);
		sc.close();
		

	}
}