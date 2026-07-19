import java.util.*;
class login
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("enter email:");
		String email=sc.nextLine();
		System.out.print("enter password:");
		String password=sc.nextLine();
		if (email.matches("^[A-Za-z0-9]+@gmail.com$")&& password.length()>=6)
		{
			System.out.println("login successful");
			{
				System.out.println("product list");
				System.out.println("1.laptop");
				System.out.println("2.mouse");
				System.out.println("3.keyboard");
			}
		}
		else
		{
			System.out.println("inlogin");
		}
	}
}