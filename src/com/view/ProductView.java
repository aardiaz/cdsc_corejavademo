package com.view;

import java.util.List;
import java.util.Scanner;

import com.model.Product;
import com.service.ProductService;
import com.serviceImpl.ProductServiceImpl;

public class ProductView {

	public static void main(String[] args) {

		 //add();
		//getAll();
		//delete();
	}

	// add product
	static void add() {

		ProductService service = new ProductServiceImpl();
		char flag = 'y';
		
       Scanner sc = new Scanner(System.in);
		
		do {
			Product pd = new Product();

			System.out.println("Enter product id :");
			pd.setId(sc.nextInt());
			
			System.out.println("Enter product name :");
			pd.setName(sc.next());
			
			System.out.println("Enter product company :");
			pd.setCompany(sc.next());
			
			System.out.println("Enter product price :");
			pd.setPrice(sc.nextDouble());

			service.addProduct(pd);
			
			System.out.println("Do you want to add more products (y/n) :");
			flag = sc.next().charAt(0);
			
		} while (flag == 'y');

	}

	// get all products
	static void getAll() {

		ProductService service = new ProductServiceImpl();
		List<Product> list = service.getAllProducts();
		System.out.println(list);

		// service.getAllProducts().forEach(System.out::println);
	}

	// delete product
	static void delete() {

		ProductService service = new ProductServiceImpl();
		service.deleteProduct(2);// index = 0
		// get all products after deletions
		getAll();
	}
}
