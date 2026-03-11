package com.service;

import java.util.List;

import com.model.Product;

public interface ProductService {

	void addProduct(Product product);

	void deleteProduct(int id);

	List<Product> getAllProducts();

	void updateProduct(Product pd);

	List<Product> searchProduct(String sdata);

	Product getProductById(int id);
}
