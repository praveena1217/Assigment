import java.util.*;
class Demo
{
	public static void main(String[] args)
	{
		ArrayList<Employee>list=new ArrayList<>();
		list.add(new Employee(1,"Arun",35000,"HR"));
		list.add(new Employee(2,"Bala",45000,"IT"));
		list.add(new Employee(3,"Dinesh",55000,"Sales"));
		list.add(new Employee(4,"Dhilip",25000,"Java Developer"));
		list.add(new Employee(5,"Ajith",15000,"Manager"));
		list.add(new Employee(6,"Srikanth",35000,"Trainer"));
		list.add(new Employee(7,"Geeva",40000,"Python Developer"));
		list.add(new Employee(8,"Prem",30000,"webdesigner"));
		list.add(new Employee(9,"Suriya",35000,"Team leader"));
		list.add(new Employee(10,"Mani",80000,"Mareting"));
		System.out.println("salery>30000");
		for(Employee e:list)
		{
			if(e.salary>30000)
			{
				System.out.println(e.name+" "+e.salary);
			}
		}
		System.out.println("\n group by department");
		for(Employee e:list)
		{
			System.out.println(e.department+" "+e.name);
		}
		Collections.sort(list,(Employee a,Employee b) -> a.name.compareTo(b.name));
		System.out.println("\n sorted by name");
		for(Employee e:list)
		{
			System.out.println(e.name);
		}
	}
}
class Employee
{
	int id;
	String name;
	double salary;
	String department;
	Employee(int id,String name,double salary,String department)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
		this.department=department;
	}
}