package com.view;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.model.Product;
import com.service.ProductService;
import com.serviceImpl.ProductServiceImpl;

public class ProductList extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JLabel lblNewLabel;
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductList frame = new ProductList();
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
	public ProductList() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 694, 478);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(54, 74, 569, 298);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Id", "Name", "Price", "Company"
			}
		));
		scrollPane.setViewportView(table);
		
		lblNewLabel = new JLabel("ProductList");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 26));
		lblNewLabel.setBounds(220, 11, 303, 44);
		contentPane.add(lblNewLabel);
		
		btnNewButton = new JButton("Delete");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(table.getSelectedRow() < 0) {
					JOptionPane.showMessageDialog(null, "plz. select any row");
					return;
				}
				
				int srow = table.getSelectedRow();
				int pid = (int) table.getModel().getValueAt(srow, 0);
				
				ProductService  service = new ProductServiceImpl();
				service.deleteProduct(pid);
				
				JOptionPane.showMessageDialog(null, "deleted success");
				
				//get all after deleted
				displayData();
			}
		});
		btnNewButton.setBounds(449, 390, 89, 23);
		contentPane.add(btnNewButton);
		
		displayData();
	}
	
	//display data in jtable
	private void displayData() {
		
		ProductService service = new ProductServiceImpl();
		List<Product> plist = service.getAllProducts();
		
		
		 DefaultTableModel  tmodel = (DefaultTableModel) table.getModel();
		 tmodel.setRowCount(0);//reset table data
		
		 for(Product pd : plist) {
			 tmodel.addRow(new Object[] {pd.getId(),pd.getName(),pd.getPrice(),pd.getCompany()});
		 }
	}
}
