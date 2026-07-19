import java.util.*;
class ProductCRUD
{
	static ArrayList<Product>list=new ArrayList<>();
	static void addproduct(Product p)
	{
		list.add(p);
	}
	static void listproduct()
	{
		for(Product p:list)
		{
			System.out.println(p.id+" "+p.name+" "+p.price+" "+p.qty);
		}
	}
	static void updateproduct(int id)
	{
		for(Product p:list)
		{
			if(p.id==id)
			{
				p.price=2000;
				p.qty=10;
			}
		}
	}
	static void deleteproduct(int id)
	{
		list.removeIf(p -> p.id==id);
	}
	public void main(String[] args)
	{
		addproduct(new Product(1,"laptop",50000,5));
		addproduct(new Product(2,"mouse",500,20));
		System.out.println("product list");
		listproduct();
		updateproduct(2);
		System.out.println("\n after update");
		listproduct();
		deleteproduct(1);
		System.out.println("\n after delete");
		listproduct();
	}
}
class Product
{
	int id;
	String name;
	double price;
	int qty;
	Product(int id,String name,double price,int qty)
	{
		this.id=id;
		this.name=name;
		this.price=price;
		this.qty=qty;
	}
}