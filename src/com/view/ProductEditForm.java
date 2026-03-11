package com.view;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.model.Product;
import com.service.ProductService;
import com.serviceImpl.ProductServiceImpl;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ProductEditForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameTxt;
	private JTextField priceTxt;
	private JComboBox companyTxt;
	private int pid;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductEditForm frame = new ProductEditForm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ProductEditForm() {
		setTitle("ProductForm");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 581, 503);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Product Details");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(180, 11, 267, 47);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setBounds(130, 117, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		nameTxt = new JTextField();
		nameTxt.setBounds(205, 95, 242, 59);
		contentPane.add(nameTxt);
		nameTxt.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Price");
		lblNewLabel_2.setBounds(123, 201, 46, 14);
		contentPane.add(lblNewLabel_2);
		
		priceTxt = new JTextField();
		priceTxt.setBounds(205, 179, 242, 52);
		contentPane.add(priceTxt);
		priceTxt.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Company");
		lblNewLabel_3.setBounds(123, 265, 53, 21);
		contentPane.add(lblNewLabel_3);
		
		  companyTxt = new JComboBox();
		companyTxt.setModel(new DefaultComboBoxModel(new String[] {"select", "DELL", "CG", "GOLD STAR", "SAMSUNG", "APPLE", "LG"}));
		companyTxt.setBounds(205, 253, 242, 59);
		contentPane.add(companyTxt);
		
		JButton btnNewButton = new JButton("Update ");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//get data from product form and set to object
				
				Product p = new Product();
				p.setId(pid);
				p.setName(nameTxt.getText());
				p.setPrice(Double.parseDouble(priceTxt.getText()));
				p.setCompany(companyTxt.getSelectedItem().toString());
				
				//call method to save data
				ProductService service	= new ProductServiceImpl();
				service.updateProduct(p);
				
				JOptionPane.showMessageDialog(null, "Product update Successfully");
				
				new ProductList().setVisible(true);
				dispose();
			}
		});
		btnNewButton.setBounds(241, 341, 181, 59);
		contentPane.add(btnNewButton);
	}
	
	public void setDataToEdit(int id) {
		
		ProductService service = new ProductServiceImpl();
		Product p = service.getProductById(id);

		pid = id;
		nameTxt.setText(p.getName());
		priceTxt.setText(String.valueOf(p.getPrice()));
		companyTxt.setSelectedItem(p.getCompany());
	}
	
}
