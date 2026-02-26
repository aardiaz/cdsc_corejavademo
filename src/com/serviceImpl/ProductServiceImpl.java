package com.serviceImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import com.model.Product;
import com.service.ProductService;

public class ProductServiceImpl implements ProductService {

	static List<Product> plist = new ArrayList<>();

	@Override
	public void addProduct(Product product) {

		// register driver
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			// getConnection(url,un,psw)
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdscdb", "root", "1234");

			String sql = "insert into product(name,price,company)values(?,?,?)";
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, product.getName());
			pstm.setDouble(2, product.getPrice());
			pstm.setString(3, product.getCompany());

			pstm.execute();
			System.out.println("Product added successfully");

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

//		plist.add(product);
//		 System.out.println("Product added successfully Size = "+plist.size());
	}

	@Override
	public void deleteProduct(int index) {

		plist.remove(index);
	}

	@Override
	public List<Product> getAllProducts() {

		return plist;
	}

}
