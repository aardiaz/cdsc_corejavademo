package com.serviceImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.db.DB;
import com.model.Product;
import com.service.ProductService;

public class ProductServiceImpl implements ProductService {

	// static List<Product> plist = new ArrayList<>();

	@Override
	public void addProduct(Product product) {

		// register driver
		try {

			String sql = "insert into product(name,price,company)values(?,?,?)";
			PreparedStatement pstm = DB.getDbCon().prepareStatement(sql);
			pstm.setString(1, product.getName());
			pstm.setDouble(2, product.getPrice());
			pstm.setString(3, product.getCompany());

			pstm.execute();
			System.out.println("Product added successfully");

		} catch (Exception e) {
			e.printStackTrace();
		}

//		plist.add(product);
//		 System.out.println("Product added successfully Size = "+plist.size());
	}

	@Override
	public void deleteProduct(int id) {

		try {
			// delete sql
			String sql = "delete from product where id= " + id;
			Statement stm = DB.getDbCon().createStatement();

			stm.execute(sql);

		} catch (Exception e) {
			e.printStackTrace();
		}

		// plist.remove(id);
	}

	@Override
	public List<Product> getAllProducts() {

		List<Product> plist = new ArrayList<>();

		try {

			// delete sql
			String sql = "select * from product";
			Statement stm = DB.getDbCon().createStatement();

			ResultSet rs = stm.executeQuery(sql);
			while (rs.next()) {

				Product p = new Product();

				p.setId(rs.getInt("id"));
				p.setName(rs.getString("name"));
				p.setPrice(rs.getDouble("price"));
				p.setCompany(rs.getString("company"));

				plist.add(p);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return plist;
	}

	@Override
	public void updateProduct(Product product) {
		 
		try {

			String sql = "update product set name=?,price=?,company=? where id = ? ";
			PreparedStatement pstm = DB.getDbCon().prepareStatement(sql);
			pstm.setString(1, product.getName());
			pstm.setDouble(2, product.getPrice());
			pstm.setString(3, product.getCompany());
			pstm.setInt(4, product.getId());
			pstm.execute();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Product> searchProduct(String sdata) {
		 
		List<Product> plist = new ArrayList<>();

		try {

			// delete sql
			String sql = "select * from product where name like '%"+sdata+"%' OR company like '%"+sdata+"%'   ";
			Statement stm = DB.getDbCon().createStatement();

			ResultSet rs = stm.executeQuery(sql);
			while (rs.next()) {

				Product p = new Product();

				p.setId(rs.getInt("id"));
				p.setName(rs.getString("name"));
				p.setPrice(rs.getDouble("price"));
				p.setCompany(rs.getString("company"));

				plist.add(p);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return plist;
	}

	@Override
	public Product getProductById(int id) {
		 
		Product p = new Product();
		try {

			// delete sql
			String sql = "select * from product where id = "+id;
			Statement stm = DB.getDbCon().createStatement();

			ResultSet rs = stm.executeQuery(sql);
			if(rs.next()) {
				p.setId(rs.getInt("id"));
				p.setName(rs.getString("name"));
				p.setPrice(rs.getDouble("price"));
				p.setCompany(rs.getString("company"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return p;
	}

}
