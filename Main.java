package project;
import java.util.*;

public class Main {
	public static final String GREEN = "\u001B[32m";
	public static final String RED   = "\u001B[31m";
	public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {
		HashMap<Integer,Character> h=new HashMap<>();
		int n=10;
		Scanner sc=new Scanner(System.in);
		int reward=0;
		char ans;
		h.put(1,'B');
		h.put(2,'B');
		h.put(3,'C');
		h.put(4,'C');
		h.put(5,'C');
		h.put(6,'D');
		h.put(7,'B');
		h.put(8,'B');
		h.put(9,'B');
		h.put(10,'D');
		int ch1=1;
		int ch2=1;
		System.out.println("Welcome To The Core Java Challenge");
		System.out.println("Please Enter your name :");
		String s=sc.nextLine();
		System.out.println("Hello "+s+" Let's start the quiz ");
		System.out.println("1. What happens if a class has no constructor defined?");
		System.out.println("  A. Compilation error occurs");
		System.out.println("  B. JVM provides a default constructor");
		System.out.println("  C. Object cannot be created");
		System.out.println("  D. Program runs but object is null");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
			 if(ch1!=0)
			{
				System.out.println("B. JVM provides a default constructor");
				System.out.println("C. Object cannot be created");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			 if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 45%");
				System.out.println("The percentage of Option C is 10%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
				System.out.println("B. JVM provides a default constructor");
				System.out.println("C. Object cannot be created");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
				}
			}
			}
			
		}
		if(ans!='E' && h.get(1)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
			
		}
		
		
		System.out.println("2. Which keyword prevents a variable from being modified after initialization?");
		System.out.println("  A.Static");
		System.out.println("  B. final");
		System.out.println("  C.const");
		System.out.println("  D.volatile");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println("B. final");
				System.out.println("C.const");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 45%");
				System.out.println("The percentage of Option C is 10%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
				System.out.println("B. final");
				System.out.println("C.const");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
				}
				
			}
			}
			
		}
		if(h.get(2)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		}
		
		System.out.println("3. Which of the following allows multiple methods with the same name but different parameters?");
		System.out.println("  A.Inheritance");
		System.out.println("  B.Method Overriding");
		System.out.println("  C.Method Overloading");
		System.out.println("  D.Abstraction");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
			 if(ch1!=0)
			{
				System.out.println("B.Method Overriding");
				System.out.println("C.Method Overloading");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			 if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 10%");
				System.out.println("The percentage of Option C is 45%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(3)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		
		}
		
		
		System.out.println("4. Which memory area stores instance variables in Java?");
		System.out.println("  A.Static");
		System.out.println("  B.Method Area");
		System.out.println("  C.Heap");
		System.out.println("  D.Register");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println("B.Method Area");
				System.out.println("C.Heap");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 10%");
				System.out.println("The percentage of Option C is 45%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(4)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		}
		
		System.out.println("5.What is the output of the following code?\\nSystem.out.println(10+20+\"java\"");
		System.out.println("  A.java30");
		System.out.println("  B.1020java");
		System.out.println("  C.30java");
		System.out.println("  D.Complilation Error");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println("B.1020java");
				System.out.println("C.30java");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 10%");
				System.out.println("The percentage of Option C is 45%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(5)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		}
		
		System.out.println("6.Which of the following cannot be declared as static?");
		System.out.println("  A.Variable");
		System.out.println("  B.Method");
		System.out.println("  C.Block");
		System.out.println("  D.Constructor");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println(" B.Method");
				System.out.println("D.Constructor");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 10%");
				System.out.println("The percentage of Option C is 20%");
				System.out.println("The percentage of Option D is 45%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(6)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		}
		
		System.out.println("7.Which keyword is used to inherit a class in java?");
		System.out.println("  A.Implements");
		System.out.println("  B.Extends");
		System.out.println("  C.Inherits");
		System.out.println("  D.Interface");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println(" B.Extends");
				System.out.println(" D.Interface");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 45%");
				System.out.println("The percentage of Option C is 10%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(7)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		}
		
		System.out.println("8.Which memory area stores objects in java?");
		System.out.println("  A.Stack");
		System.out.println("  B.Heap");
		System.out.println("  C.Method");
		System.out.println("  D.Register");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println("B.Heap");
				System.out.println("D.Register");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 45%");
				System.out.println("The percentage of Option C is 10%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(8)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		}
		
		System.out.println("9.Which keyword is used to create an object?");
		System.out.println("  A.class");
		System.out.println("  B.new");
		System.out.println("  C.create");
		System.out.println("  D.object");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println("B.new");
				System.out.println("D.object");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 45%");
				System.out.println("The percentage of Option C is 10%");
				System.out.println("The percentage of Option D is 20%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(9)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
		}
		
		System.out.println("10.Which access modifier allows maximum visibility?");
		System.out.println("  A.private");
		System.out.println("  B.protected");
		System.out.println("  C.default");
		System.out.println("  D.public");
		System.out.println("  E. Take a life line :");
		ans=sc.next().trim().toUpperCase().charAt(0);
		if(ans=='E' && ch1==0 && ch2==0)
		{
			System.out.println("Your lifelines are completed please select one of above options");
			ans=sc.next().trim().toUpperCase().charAt(0);
		}
		if(ans=='E' && (ch1!=0 || ch2!=0))
		{
			System.out.println("Choose the life line \n   1.50-50\n   2.Audience Poll ");
			int ch=sc.nextInt();
			if(ch==1){
				if(ch1!=0)
			{
				System.out.println("B.protected");
				System.out.println("D.public");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch1=0;
			}
			else
			{
				System.out.println("Your lifeline count of 50-50 is completed, Please select Other lifeline");
				ch=sc.nextInt();
			}
			}
			if(ch==2){
			if(ch2!=0)
			{
				System.out.println("The percentage of Option A  is 25%");
				System.out.println("The percentage of Option B is 10%");
				System.out.println("The percentage of Option C is 20%");
				System.out.println("The percentage of Option D is 45%");
				System.out.println("Please Select the option :");
				ans=sc.next().trim().toUpperCase().charAt(0);
				ch2=0;
			}
			else
			{
				System.out.println("Your lifeline count of Audience Poll is completed, Please select Other lifeline");
				ch=sc.nextInt();
				if(ch==1) {
					System.out.println("B. JVM provides a default constructor");
					System.out.println("C. Object cannot be created");
					System.out.println("Please Select the option :");
					ans=sc.next().trim().toUpperCase().charAt(0);
					ch1=0;
					}
			}
			}
			
		}
		if(h.get(10)!=ans)
		{
	      System.out.println(RED+"Your answer is Incorrect"+RESET);
	      System.out.println("Your total reward="+reward);
	      System.out.println("Your Quiz has been completed");
	      return;
		}
		else
		{
			System.out.println(GREEN+"Your answer is correct"+RESET);
			reward+=100;
			System.out.println("You earned reward of "+reward);
			System.out.println("CONGRATULATIONS 👏🎉 you have successfully completed all the questions!");
		}
		
	}
}
