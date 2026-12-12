package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Color;
import javax.swing.JTabbedPane;
import java.awt.Font;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Interfaz extends JFrame {
	private JTable table;
	private JTextField textField_Marca;
	private JTextField textField_Modelo;
	private JTextField textField_Año;
	private JTextField textField_Placa;
	private JTextField textField_Tarifa;
	private JTextField textField_DiasRenta;
	private JTextField textField_IdReserva;
	private JTextField textField_Nombre;
	private JTextField textField_Telefono;
	private JTextField textField_Correo;
	private JTextField textField_Licencia;
	public Interfaz() {
		getContentPane().setLayout(new BorderLayout(10, 10));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		getContentPane().add(tabbedPane, BorderLayout.NORTH);
		
		JPanel Nueva_Reservacion = new JPanel();
		tabbedPane.addTab("Nueva Reservación", null, Nueva_Reservacion, null);
		
		table = new JTable();
		table.setBackground(new Color(255, 255, 255));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Marca", "Modelo", "A\u00F1o", "Placa", "Tarifa diaria", "Disponibilidad"
			}
		));
		
		JPanel Inventario = new JPanel();
		tabbedPane.addTab("Inventario", null, Inventario, null);
		Inventario.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setViewportView(table);
		Inventario.add(scrollPane_1, BorderLayout.WEST);
		
		JPanel panel_1_1 = new JPanel();
		Inventario.add(panel_1_1, BorderLayout.CENTER);
		
		JLabel lblNewLabel_6 = new JLabel("Filtro:");
		
		JComboBox comboBox_Filtro = new JComboBox();
		comboBox_Filtro.setModel(new DefaultComboBoxModel(new String[] {"Todos", "Disponible", "No disponible"}));
		
		JButton btn_RegistrarVehiculo = new JButton("Registrar vehículo");
		btn_RegistrarVehiculo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_RegistrarVehiculo.setBackground(new Color(255, 255, 255));
		
		JLabel lblNewLabel_5_1 = new JLabel("Tarifa diaria:");
		lblNewLabel_5_1.setHorizontalAlignment(SwingConstants.LEFT);
		
		JLabel lblNewLabel_4_1 = new JLabel("Placa:");
		lblNewLabel_4_1.setHorizontalAlignment(SwingConstants.LEFT);
		
		JLabel lblNewLabel_3_1 = new JLabel("Año:");
		lblNewLabel_3_1.setHorizontalAlignment(SwingConstants.LEFT);
		
		JLabel lblNewLabel_2_1 = new JLabel("Modelo:");
		lblNewLabel_2_1.setHorizontalAlignment(SwingConstants.LEFT);
		
		JLabel lblNewLabel_1_1 = new JLabel("Marca:");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.LEFT);
		
		textField_Marca = new JTextField();
		textField_Marca.setColumns(10);
		
		textField_Modelo = new JTextField();
		textField_Modelo.setColumns(10);
		
		textField_Año = new JTextField();
		textField_Año.setColumns(10);
		
		textField_Placa = new JTextField();
		textField_Placa.setColumns(10);
		
		textField_Tarifa = new JTextField();
		textField_Tarifa.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Registrar nuevo vehículo");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		
		JLabel lblFiltrarTabla = new JLabel("Filtrar tabla");
		lblFiltrarTabla.setHorizontalAlignment(SwingConstants.CENTER);
		lblFiltrarTabla.setFont(new Font("Tahoma", Font.BOLD, 12));
		GroupLayout gl_panel_1_1 = new GroupLayout(panel_1_1);
		gl_panel_1_1.setHorizontalGroup(
			gl_panel_1_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1_1.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_1_1.createSequentialGroup()
							.addComponent(lblNewLabel_6)
							.addPreferredGap(ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
							.addComponent(comboBox_Filtro, GroupLayout.PREFERRED_SIZE, 151, GroupLayout.PREFERRED_SIZE))
						.addComponent(lblFiltrarTabla, GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE)
						.addGroup(Alignment.TRAILING, gl_panel_1_1.createSequentialGroup()
							.addGroup(gl_panel_1_1.createParallelGroup(Alignment.TRAILING)
								.addGroup(gl_panel_1_1.createSequentialGroup()
									.addGroup(gl_panel_1_1.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_panel_1_1.createParallelGroup(Alignment.LEADING, false)
											.addComponent(lblNewLabel_5_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
											.addComponent(lblNewLabel_4_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
											.addComponent(lblNewLabel_3_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
											.addComponent(lblNewLabel_2_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
										.addComponent(lblNewLabel_1_1))
									.addGap(18)
									.addGroup(gl_panel_1_1.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_panel_1_1.createSequentialGroup()
											.addComponent(textField_Tarifa, GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
											.addPreferredGap(ComponentPlacement.RELATED))
										.addComponent(textField_Placa, 133, 133, 133)
										.addComponent(textField_Año, 133, 133, 133)
										.addComponent(textField_Marca, GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
										.addComponent(textField_Modelo, GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)))
								.addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, 211, Short.MAX_VALUE))
							.addGap(1))
						.addComponent(btn_RegistrarVehiculo, GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE)))
		);
		gl_panel_1_1.setVerticalGroup(
			gl_panel_1_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1_1.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblFiltrarTabla, GroupLayout.PREFERRED_SIZE, 15, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(comboBox_Filtro, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNewLabel_6))
					.addGap(30)
					.addComponent(lblNewLabel)
					.addGap(15)
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(textField_Marca, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNewLabel_1_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Modelo, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_3_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Año, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_4_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Placa, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_5_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Tarifa, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addComponent(btn_RegistrarVehiculo, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(141, Short.MAX_VALUE))
		);
		panel_1_1.setLayout(gl_panel_1_1);
		
		JPanel Gestionar_Reservacion = new JPanel();
		tabbedPane.addTab("Gestionar Reservación", null, Gestionar_Reservacion, null);
		Gestionar_Reservacion.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(210, 210, 210));
		Gestionar_Reservacion.add(panel, BorderLayout.NORTH);
		
		JLabel lblNewLabel_1 = new JLabel("ID de Reserva:");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		
		textField_IdReserva = new JTextField();
		textField_IdReserva.setColumns(45);
		
		JButton btn_Buscar = new JButton("Buscar");
		btn_Buscar.setFont(new Font("Tahoma", Font.BOLD, 10));
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addGap(40)
					.addComponent(lblNewLabel_1)
					.addGap(5)
					.addComponent(textField_IdReserva, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(5)
					.addComponent(btn_Buscar)
					.addContainerGap(278, Short.MAX_VALUE))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createSequentialGroup()
							.addGap(4)
							.addComponent(lblNewLabel_1))
						.addGroup(gl_panel.createSequentialGroup()
							.addGap(1)
							.addComponent(textField_IdReserva, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addComponent(btn_Buscar))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		panel.setLayout(gl_panel);
		
		JPanel panel_1 = new JPanel();
		Gestionar_Reservacion.add(panel_1, BorderLayout.CENTER);
		
		JLabel lblNewLabel_2 = new JLabel("Categoría:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_2 = new JLabel("Vehículo:");
		lblNewLabel_2_2.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_3 = new JLabel("Días a rentar:");
		lblNewLabel_2_3.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_4 = new JLabel("Seguro del vehículo:");
		lblNewLabel_2_4.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_5 = new JLabel("Datos del Cliente");
		lblNewLabel_2_5.setFont(new Font("Tahoma", Font.BOLD, 12));
		
		JLabel lblNewLabel_2_6 = new JLabel("Nombre:");
		lblNewLabel_2_6.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_7 = new JLabel("Teléfono:");
		lblNewLabel_2_7.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_8 = new JLabel("Correo:");
		lblNewLabel_2_8.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_9 = new JLabel("Licencia:");
		lblNewLabel_2_9.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JComboBox comboBox_Categoria = new JComboBox();
		
		JLabel lblNewLabel_2_10 = new JLabel("");
		lblNewLabel_2_10.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JComboBox comboBox_Vehiculo = new JComboBox();
		
		textField_DiasRenta = new JTextField();
		textField_DiasRenta.setColumns(10);
		
		JCheckBox chckbx_Basico = new JCheckBox("Básico");
		chckbx_Basico.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JCheckBox chckbx_Amplio = new JCheckBox("Amplio");
		chckbx_Amplio.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		textField_Nombre = new JTextField();
		textField_Nombre.setColumns(10);
		
		textField_Telefono = new JTextField();
		textField_Telefono.setColumns(10);
		
		textField_Correo = new JTextField();
		textField_Correo.setColumns(10);
		
		textField_Licencia = new JTextField();
		textField_Licencia.setColumns(10);
		
		JButton btn_CancelarReservacion = new JButton("Cancelar Reservación");
		btn_CancelarReservacion.setForeground(new Color(185, 0, 0));
		btn_CancelarReservacion.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JButton btn_GuardarCambios = new JButton("Guardar Cambios");
		btn_GuardarCambios.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		JLabel lblNewLabel_2_5_1 = new JLabel("Datos del Vehículo");
		lblNewLabel_2_5_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		GroupLayout gl_panel_1 = new GroupLayout(panel_1);
		gl_panel_1.setHorizontalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addGap(38)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(btn_GuardarCambios, GroupLayout.PREFERRED_SIZE, 145, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(btn_CancelarReservacion))
						.addComponent(lblNewLabel_2_5_1, GroupLayout.PREFERRED_SIZE, 352, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(lblNewLabel_2_8, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(textField_Correo, GroupLayout.PREFERRED_SIZE, 183, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(lblNewLabel_2_7, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(textField_Telefono, GroupLayout.PREFERRED_SIZE, 183, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(lblNewLabel_2_6, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(textField_Nombre, GroupLayout.PREFERRED_SIZE, 183, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_1.createParallelGroup(Alignment.TRAILING, false)
							.addComponent(lblNewLabel_2_5, GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
							.addGroup(gl_panel_1.createSequentialGroup()
								.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
									.addGroup(gl_panel_1.createSequentialGroup()
										.addComponent(lblNewLabel_2_4, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addPreferredGap(ComponentPlacement.RELATED)
										.addComponent(chckbx_Basico)
										.addGap(18)
										.addComponent(chckbx_Amplio, GroupLayout.PREFERRED_SIZE, 59, GroupLayout.PREFERRED_SIZE))
									.addGroup(gl_panel_1.createSequentialGroup()
										.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
											.addComponent(lblNewLabel_2_2, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
											.addComponent(lblNewLabel_2_3, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
											.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE))
										.addPreferredGap(ComponentPlacement.RELATED)
										.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
											.addComponent(comboBox_Categoria, 0, 184, Short.MAX_VALUE)
											.addComponent(textField_DiasRenta, GroupLayout.DEFAULT_SIZE, 184, Short.MAX_VALUE)
											.addComponent(comboBox_Vehiculo, 0, 184, Short.MAX_VALUE))))
								.addPreferredGap(ComponentPlacement.RELATED)
								.addComponent(lblNewLabel_2_10, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)))
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(lblNewLabel_2_9, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(textField_Licencia, GroupLayout.PREFERRED_SIZE, 183, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(301, Short.MAX_VALUE))
		);
		gl_panel_1.setVerticalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel_2_5_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(comboBox_Categoria, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2_2, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNewLabel_2_10, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(comboBox_Vehiculo, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.TRAILING)
						.addComponent(lblNewLabel_2_3, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_DiasRenta, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2_4, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(chckbx_Basico, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
						.addComponent(chckbx_Amplio, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE))
					.addGap(27)
					.addComponent(lblNewLabel_2_5, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2_6, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Nombre, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2_7, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Telefono, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2_8, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Correo, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2_9, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE)
						.addComponent(textField_Licencia, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(btn_GuardarCambios, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
						.addComponent(btn_CancelarReservacion, GroupLayout.PREFERRED_SIZE, 26, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(57, Short.MAX_VALUE))
		);
		panel_1.setLayout(gl_panel_1);
	}
	public JTextField getTextField_Marca() {
		return textField_Marca;
	}
	public JTextField getTextField_Modelo() {
		return textField_Modelo;
	}
	public JTextField getTextField_Año() {
		return textField_Año;
	}
	public JTextField getTextField_Placa() {
		return textField_Placa;
	}
	public JTextField getTextField_Tarifa() {
		return textField_Tarifa;
	}
	public JTextField getTextField_DiasRenta() {
		return textField_DiasRenta;
	}
	public JTextField getTextField_IdReserva() {
		return textField_IdReserva;
	}
	public JTextField getTextField_Nombre() {
		return textField_Nombre;
	}
	public JTextField getTextField_Telefono() {
		return textField_Telefono;
	}
	public JTextField getTextField_Correo() {
		return textField_Correo;
	}
	public JTextField getTextField_Licencia() {
		return textField_Licencia;
	}
}
