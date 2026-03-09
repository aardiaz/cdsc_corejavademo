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

public class ProductForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameTxt;
	private JTextField priceTxt;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductForm frame = new ProductForm();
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
	public ProductForm() {
		setTitle("ProductForm");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
		
		JComboBox companyTxt = new JComboBox();
		companyTxt.setModel(new DefaultComboBoxModel(new String[] {"select", "DELL", "CG", "GOLD STAR", "SAMSUNG", "APPLE", "LG"}));
		companyTxt.setBounds(205, 253, 242, 59);
		contentPane.add(companyTxt);
		
		JButton btnNewButton = new JButton("Add ");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//get data from product form and set to object
				
				Product p = new Product();
				p.setName(nameTxt.getText());
				p.setPrice(Double.parseDouble(priceTxt.getText()));
				p.setCompany(companyTxt.getSelectedItem().toString());
				
				//call method to save data
				ProductService service	= new ProductServiceImpl();
				service.addProduct(p);
				
				JOptionPane.showMessageDialog(null, "Product Added Successfully");
			}
		});
		btnNewButton.setBounds(241, 341, 181, 59);
		contentPane.add(btnNewButton);
	}
}
