package com.view;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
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
	private JTextField nameTxt;
	private JLabel lblNewLabel_2;
	private JTextField priceTxt;
	private JLabel lblNewLabel_3;
	private JButton btnNewButton_2;
	private int pid;
	private JTextField searchTxt;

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
		setBounds(100, 100, 877, 478);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(282, 62, 569, 298);
		contentPane.add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "Id", "Name", "Price", "Company" }));
		scrollPane.setViewportView(table);

		lblNewLabel = new JLabel("ProductList");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 26));
		lblNewLabel.setBounds(220, 11, 303, 44);
		contentPane.add(lblNewLabel);

		JComboBox companyTxt = new JComboBox();
		companyTxt.setModel(new DefaultComboBoxModel(
				new String[] { "select", "DELL", "CG", "GOLD STAR", "SAMSUNG", "APPLE", "LG" }));
		companyTxt.setBounds(97, 211, 159, 44);
		contentPane.add(companyTxt);

		JButton btnNewButton_1 = new JButton("Edit");
		btnNewButton_1.setBounds(525, 390, 89, 23);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (table.getSelectedRow() < 0) {
					JOptionPane.showMessageDialog(null, "plz. select any row");
					return;
				}

				int srow = table.getSelectedRow();
				pid = (int) table.getModel().getValueAt(srow, 0);
				
				ProductEditForm  editForm = new ProductEditForm();
				editForm.setDataToEdit(pid);
				editForm.setVisible(true);

//				nameTxt.setText(table.getModel().getValueAt(srow, 1).toString());
//				priceTxt.setText(table.getModel().getValueAt(srow, 2).toString());
//				companyTxt.setSelectedItem(table.getModel().getValueAt(srow, 3).toString());

			}
		});
		contentPane.add(btnNewButton_1);

		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setBounds(24, 89, 63, 14);
		contentPane.add(lblNewLabel_1);

		nameTxt = new JTextField();
		nameTxt.setBounds(97, 74, 163, 44);
		contentPane.add(nameTxt);
		nameTxt.setColumns(10);

		lblNewLabel_2 = new JLabel("Price");
		lblNewLabel_2.setBounds(24, 157, 63, 14);
		contentPane.add(lblNewLabel_2);

		searchTxt = new JTextField();
		searchTxt.setBounds(677, 29, 163, 28);
		contentPane.add(searchTxt);
		searchTxt.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {

				String sdata = searchTxt.getText().trim();
				ProductService service = new ProductServiceImpl();
				List<Product> plist = service.searchProduct(sdata);

				DefaultTableModel tmodel = (DefaultTableModel) table.getModel();
				tmodel.setRowCount(0);// reset table data

				for (Product pd : plist) {
					tmodel.addRow(new Object[] { pd.getId(), pd.getName(), pd.getPrice(), pd.getCompany() });
				}

			}
		});
		searchTxt.setColumns(10);

		JLabel lblNewLabel_4 = new JLabel("Search");
		lblNewLabel_4.setBounds(584, 32, 46, 14);
		contentPane.add(lblNewLabel_4);

		priceTxt = new JTextField();
		priceTxt.setColumns(10);
		priceTxt.setBounds(97, 142, 163, 44);
		contentPane.add(priceTxt);

		lblNewLabel_3 = new JLabel("Company");
		lblNewLabel_3.setBounds(24, 224, 63, 14);
		contentPane.add(lblNewLabel_3);

		btnNewButton_2 = new JButton("Update");
		btnNewButton_2.setBounds(100, 280, 149, 44);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				Product pd = new Product();
				pd.setId(pid);
				pd.setName(nameTxt.getText());
				pd.setPrice(Double.parseDouble(priceTxt.getText()));
				pd.setCompany(companyTxt.getSelectedItem().toString());

				ProductService service = new ProductServiceImpl();
				service.updateProduct(pd);

				JOptionPane.showMessageDialog(null, "updated success");

				// get all after update
				displayData();
			}
		});
		contentPane.add(btnNewButton_2);

		btnNewButton = new JButton("Delete");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (table.getSelectedRow() < 0) {
					JOptionPane.showMessageDialog(null, "plz. select any row");
					return;
				}

				int srow = table.getSelectedRow();
				int pid = (int) table.getModel().getValueAt(srow, 0);

				ProductService service = new ProductServiceImpl();
				service.deleteProduct(pid);

				JOptionPane.showMessageDialog(null, "deleted success");

				// get all after deleted
				displayData();
			}
		});
		btnNewButton.setBounds(420, 390, 89, 23);
		contentPane.add(btnNewButton);

		displayData();
	}

	// display data in jtable
	private void displayData() {

		ProductService service = new ProductServiceImpl();
		List<Product> plist = service.getAllProducts();

		DefaultTableModel tmodel = (DefaultTableModel) table.getModel();
		tmodel.setRowCount(0);// reset table data

		for (Product pd : plist) {
			tmodel.addRow(new Object[] { pd.getId(), pd.getName(), pd.getPrice(), pd.getCompany() });
		}
	}
}
