package abstract1.example;
abstract class User
{
	final int userId;
	String name;
	static String platformName = "SkillHub";
	static int totalUsers;
	
	User(final int userId,String name)
	{
		this.userId=userId;
		this.name=name;
		 totalUsers++;  
	}
	abstract void showProfile();
}
class Student extends User
{
	Student(int userId, String name) 
	{
		super(userId, name);
	}
	String enrolledCourse="Java";
	@Override
	void showProfile() 
	{
		System.out.println("Student id is :"+userId);
		System.out.println("Student name is :"+name);
		System.out.println("Course is :"+enrolledCourse);
		System.out.println("Platform Name is :"+platformName);
		System.out.println();
	}
	
}
class Instructor extends User
{
	Instructor(int userId, String name) 
	{
		super(userId, name);
	}
	String expertise="Tanuja Ma'am";
	@Override
	void showProfile() 
	{
		System.out.println("Student id is :"+userId);
		System.out.println("Student name is :"+name);
		System.out.println("Expertise is :"+expertise);
		System.out.println("Platform Name is :"+platformName);
		System.out.println();
	}
	
}
final class PlatformPolicy
{
	void showRules()
	{
		System.out.println("1) No sharing of account");
		System.out.println("2) Complete assignments on time");
		System.out.println("3) Respect instructor");
		System.out.println();
	}
}
public class Task 
{
	public static void main(String[] args)
	{
		Student obj = new Student(1,"nutan");
		obj.showProfile();
		Student obj1 = new Student(2,"pooja");
		obj1.showProfile();
		System.out.println();
		
		Instructor obj2 = new Instructor(101,"ravi");
		obj2.showProfile();
		Instructor obj3 = new Instructor(102,"raj");
		obj3.showProfile();
		System.out.println();
		
		System.out.println(User.platformName);
		System.out.println(User.totalUsers);
		
		PlatformPolicy p = new PlatformPolicy();
		p.showRules();
	}
}
