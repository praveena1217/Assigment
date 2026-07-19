import java.util.*;
class Bill
{
	public static void calculatetotal(Item[]items)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("enter number of items");
		int n=sc.nextInt();
		double total=0;
		for(int i=0;i<n;i++)
		{
			System.out.print("enter item id:");
			int id=sc.nextInt();
			System.out.print("enter quantity:");
			int qty=sc.nextInt();
			for(Item item:items)
			{
				if(item.id==id)
				{
					total=total+(item.unitprice*qty);
				}
			}
		}
		System.out.println("total bill:"+total);
	}
	public static void main(String[] args)
	{
		Item[]items={
			new Item(1,"laptop",50000),
			new Item(2,"mouse",500),
			new Item(3,"keyboard",1000)
		};
		calculatetotal(items);
	}
}
class Item
{
	int id;
	String name;
	double unitprice;
	Item(int id,String name,double unitprice)
	{
		this.id=id;
		this.name=name;
		this.unitprice=unitprice;
	}
}