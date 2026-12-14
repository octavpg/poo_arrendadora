package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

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
	private JTable table_1;
	private JTextField textField_IdCliente;
	private JTextField textField_NombreCliente;
	private JTextField textField_TelefonoCliente;
	private JTextField textField_CorreoCliente;
	private JTextField textField_LicenciaCliente;
	private JTextField textField_FechaDeReferencia;
	private JTextField textField_TotalReservaciones;
	private JTextField textField_VehículosRentados;
	private JTextField textField_IngresosTotales;
	private JTable table_2;
	private JButton btn_BuscarVehiculo;
	private JButton btn_RegistrarVehículo;
	private JButton btn_ModificarDatosVehículo;
	private JButton btn_EliminarVehiculo;
	private JButton btn_Buscar;
	private JButton btn_GuardarCambios;
	private JButton btn_CancelarReservacion;
	private JButton btn_BuscarCliente;
	private JButton btn_RegistrarCliente;
	private JButton btn_ModificarDatosCliente;
	private JButton btn_EliminarCliente;
	private JButton btn_ImprimirReporte;
	private JComboBox comboBox_FiltroFecha;
	private JComboBox comboBox_Categoria;
	private JComboBox comboBox_Vehiculo;
	private JComboBox comboBox_Filtro;
	private JCheckBox chckbx_Basico;
	private JCheckBox chckbx_Amplio;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	
	public Interfaz() {
		getContentPane().setLayout(new BorderLayout(10, 10));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		getContentPane().add(tabbedPane, BorderLayout.CENTER);
		
		table = new JTable();
			table.setBackground(new Color(255, 255, 255));
			table.setModel(new DefaultTableModel(
    		new Object[][] {},
    		new String[] { "Marca", "Modelo", "A\u00F1o", "Placa", "Tarifa diaria", "Disponibilidad" }
			) {
    		@Override
    		public boolean isCellEditable(int row, int column) {
        	return false;
    		}
		});
		
		JPanel Inventario = new JPanel();
		tabbedPane.addTab("Inventario", null, Inventario, null);
		Inventario.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setViewportView(table);
		Inventario.add(scrollPane_1, BorderLayout.CENTER);
		
		JPanel panel_1_1 = new JPanel();
		Inventario.add(panel_1_1, BorderLayout.EAST);
		
		JLabel lblNewLabel_6 = new JLabel("Filtro:");
		
		comboBox_Filtro = new JComboBox();
		comboBox_Filtro.setModel(new DefaultComboBoxModel(new String[] {"Todos", "Disponible", "No disponible"}));
		
		btn_BuscarVehiculo = new JButton("Buscar");
		btn_BuscarVehiculo.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_BuscarVehiculo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_BuscarVehiculo.setBackground(new Color(255, 255, 255));
		
		JLabel lblNewLabel_5_1 = new JLabel("Tarifa diaria:");
		lblNewLabel_5_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		JLabel lblNewLabel_4_1 = new JLabel("Placa:");
		lblNewLabel_4_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		JLabel lblNewLabel_3_1 = new JLabel("Año:");
		lblNewLabel_3_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		JLabel lblNewLabel_2_1 = new JLabel("Modelo:");
		lblNewLabel_2_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		JLabel lblNewLabel_1_1 = new JLabel("Marca:");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		textField_Marca = new JTextField();
		textField_Marca.setHorizontalAlignment(SwingConstants.LEFT);
		textField_Marca.setColumns(10);
		
		textField_Modelo = new JTextField();
		textField_Modelo.setHorizontalAlignment(SwingConstants.LEFT);
		textField_Modelo.setColumns(10);
		
		textField_Año = new JTextField();
		textField_Año.setHorizontalAlignment(SwingConstants.LEFT);
		textField_Año.setColumns(10);
		
		textField_Placa = new JTextField();
		textField_Placa.setHorizontalAlignment(SwingConstants.LEFT);
		textField_Placa.setColumns(10);
		
		textField_Tarifa = new JTextField();
		textField_Tarifa.setHorizontalAlignment(SwingConstants.LEFT);
		textField_Tarifa.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Vehículo");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		
		JLabel lblFiltrarTabla = new JLabel("Filtrar tabla");
		lblFiltrarTabla.setHorizontalAlignment(SwingConstants.CENTER);
		lblFiltrarTabla.setFont(new Font("Tahoma", Font.BOLD, 12));
		
		btn_RegistrarVehículo = new JButton("Registrar vehículo");
		btn_RegistrarVehículo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_RegistrarVehículo.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_RegistrarVehículo.setBackground(Color.WHITE);
		
		btn_ModificarDatosVehículo = new JButton("Modificar datos");
		btn_ModificarDatosVehículo.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_ModificarDatosVehículo.setBackground(Color.WHITE);
		
		btn_EliminarVehiculo = new JButton("Eliminar vehículo");
		btn_EliminarVehiculo.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_EliminarVehiculo.setForeground(new Color(185, 0, 0));
		btn_EliminarVehiculo.setBackground(Color.WHITE);
		GroupLayout gl_panel_1_1 = new GroupLayout(panel_1_1);
		gl_panel_1_1.setHorizontalGroup(
			gl_panel_1_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1_1.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel_1_1.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_panel_1_1.createSequentialGroup()
							.addComponent(lblNewLabel_6)
							.addPreferredGap(ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
							.addComponent(comboBox_Filtro, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
							.addContainerGap())
						.addGroup(gl_panel_1_1.createSequentialGroup()
							.addGroup(gl_panel_1_1.createParallelGroup(Alignment.TRAILING)
								.addComponent(lblFiltrarTabla, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
								.addComponent(lblNewLabel, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
								.addComponent(btn_EliminarVehiculo, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
								.addComponent(btn_ModificarDatosVehículo, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
								.addComponent(btn_RegistrarVehículo, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
								.addComponent(btn_BuscarVehiculo, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
								.addGroup(gl_panel_1_1.createSequentialGroup()
									.addGroup(gl_panel_1_1.createParallelGroup(Alignment.TRAILING)
										.addGroup(gl_panel_1_1.createSequentialGroup()
											.addGroup(gl_panel_1_1.createParallelGroup(Alignment.LEADING, false)
												.addComponent(lblNewLabel_1_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
												.addComponent(lblNewLabel_4_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
												.addComponent(lblNewLabel_3_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
												.addComponent(lblNewLabel_2_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
											.addGap(18))
										.addGroup(gl_panel_1_1.createSequentialGroup()
											.addComponent(lblNewLabel_5_1, GroupLayout.DEFAULT_SIZE, 64, Short.MAX_VALUE)
											.addPreferredGap(ComponentPlacement.UNRELATED)))
									.addGroup(gl_panel_1_1.createParallelGroup(Alignment.LEADING)
										.addComponent(textField_Modelo, GroupLayout.DEFAULT_SIZE, 164, Short.MAX_VALUE)
										.addGroup(gl_panel_1_1.createSequentialGroup()
											.addComponent(textField_Año, GroupLayout.DEFAULT_SIZE, 164, Short.MAX_VALUE)
											.addPreferredGap(ComponentPlacement.RELATED))
										.addComponent(textField_Placa, GroupLayout.DEFAULT_SIZE, 164, Short.MAX_VALUE)
										.addComponent(textField_Marca, GroupLayout.DEFAULT_SIZE, 164, Short.MAX_VALUE)
										.addComponent(textField_Tarifa, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 164, Short.MAX_VALUE))))
							.addGap(1))))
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
					.addGap(27)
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
						.addComponent(textField_Tarifa, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNewLabel_5_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addComponent(btn_BuscarVehiculo, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(btn_RegistrarVehículo, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(btn_ModificarDatosVehículo, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(btn_EliminarVehiculo, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(106, Short.MAX_VALUE))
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
		
		btn_Buscar = new JButton("Buscar");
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
		
		comboBox_Categoria = new JComboBox();
		
		JLabel lblNewLabel_2_10 = new JLabel("");
		lblNewLabel_2_10.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		comboBox_Vehiculo = new JComboBox();
		
		textField_DiasRenta = new JTextField();
		textField_DiasRenta.setColumns(10);
		
		chckbx_Basico = new JCheckBox("Básico");
		buttonGroup.add(chckbx_Basico);
		chckbx_Basico.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		chckbx_Amplio = new JCheckBox("Amplio");
		buttonGroup.add(chckbx_Amplio);
		chckbx_Amplio.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		textField_Nombre = new JTextField();
		textField_Nombre.setColumns(10);
		
		textField_Telefono = new JTextField();
		textField_Telefono.setColumns(10);
		
		textField_Correo = new JTextField();
		textField_Correo.setColumns(10);
		
		textField_Licencia = new JTextField();
		textField_Licencia.setColumns(10);
		
		btn_CancelarReservacion = new JButton("Cancelar Reservación");
		btn_CancelarReservacion.setForeground(new Color(185, 0, 0));
		btn_CancelarReservacion.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		btn_GuardarCambios = new JButton("Guardar Cambios");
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
		
		JPanel Clientes = new JPanel();
		tabbedPane.addTab("Clientes", null, Clientes, null);
		Clientes.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane_1_1 = new JScrollPane();
		Clientes.add(scrollPane_1_1, BorderLayout.CENTER);
		
		table_1 = new JTable();
			table_1.setModel(new DefaultTableModel(
    		new Object[][] {},
    		new String[] { "ID Cliente", "Nombre", "Tel\u00E9fono", "Correo", "Licencia" }
			) {
    		@Override
    		public boolean isCellEditable(int row, int column) {
       		 return false;
   			 }
		});
		scrollPane_1_1.setViewportView(table_1);
		
		JPanel panel_3 = new JPanel();
		Clientes.add(panel_3, BorderLayout.EAST);
		
		JLabel lblBuscarCliente = new JLabel("Cliente");
		lblBuscarCliente.setHorizontalAlignment(SwingConstants.CENTER);
		lblBuscarCliente.setFont(new Font("Tahoma", Font.BOLD, 12));
		
		JLabel lblNewLabel_1_1_1 = new JLabel("ID Cliente:");
		lblNewLabel_1_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		textField_IdCliente = new JTextField();
		textField_IdCliente.setHorizontalAlignment(SwingConstants.CENTER);
		textField_IdCliente.setColumns(10);
		
		textField_NombreCliente = new JTextField();
		textField_NombreCliente.setHorizontalAlignment(SwingConstants.CENTER);
		textField_NombreCliente.setColumns(10);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Nombre:");
		lblNewLabel_2_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Teléfono:");
		lblNewLabel_3_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		textField_TelefonoCliente = new JTextField();
		textField_TelefonoCliente.setHorizontalAlignment(SwingConstants.CENTER);
		textField_TelefonoCliente.setColumns(10);
		
		textField_CorreoCliente = new JTextField();
		textField_CorreoCliente.setHorizontalAlignment(SwingConstants.CENTER);
		textField_CorreoCliente.setColumns(10);
		
		JLabel lblNewLabel_4_1_1 = new JLabel("Correo:");
		lblNewLabel_4_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		JLabel lblNewLabel_5_1_1 = new JLabel("Licencia:");
		lblNewLabel_5_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		
		textField_LicenciaCliente = new JTextField();
		textField_LicenciaCliente.setHorizontalAlignment(SwingConstants.CENTER);
		textField_LicenciaCliente.setColumns(10);
		
		btn_BuscarCliente = new JButton("Buscar");
		btn_BuscarCliente.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_BuscarCliente.setBackground(Color.WHITE);
		
		btn_RegistrarCliente = new JButton("Registrar cliente");
		btn_RegistrarCliente.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_RegistrarCliente.setBackground(Color.WHITE);
		
		btn_ModificarDatosCliente = new JButton("Modificar datos");
		btn_ModificarDatosCliente.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_ModificarDatosCliente.setBackground(Color.WHITE);
		
		btn_EliminarCliente = new JButton("Eliminar cliente");
		btn_EliminarCliente.setForeground(new Color(185, 0, 0));
		btn_EliminarCliente.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn_EliminarCliente.setBackground(Color.WHITE);
		GroupLayout gl_panel_3 = new GroupLayout(panel_3);
		gl_panel_3.setHorizontalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addComponent(lblBuscarCliente, GroupLayout.PREFERRED_SIZE, 239, GroupLayout.PREFERRED_SIZE)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(1)
					.addComponent(lblNewLabel_1_1_1, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(textField_IdCliente, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(1)
					.addComponent(lblNewLabel_2_1_1, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(textField_NombreCliente, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(1)
					.addComponent(lblNewLabel_3_1_1, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(textField_TelefonoCliente, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(1)
					.addComponent(lblNewLabel_4_1_1, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(textField_CorreoCliente, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(1)
					.addComponent(lblNewLabel_5_1_1, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(textField_LicenciaCliente, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(10)
					.addComponent(btn_BuscarCliente, GroupLayout.PREFERRED_SIZE, 229, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(10)
					.addComponent(btn_RegistrarCliente, GroupLayout.PREFERRED_SIZE, 229, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(10)
					.addComponent(btn_ModificarDatosCliente, GroupLayout.PREFERRED_SIZE, 229, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(10)
					.addComponent(btn_EliminarCliente, GroupLayout.PREFERRED_SIZE, 229, GroupLayout.PREFERRED_SIZE))
		);
		gl_panel_3.setVerticalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(10)
					.addComponent(lblBuscarCliente)
					.addGap(20)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addGap(3)
							.addComponent(lblNewLabel_1_1_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE))
						.addComponent(textField_IdCliente, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addGap(3)
							.addComponent(lblNewLabel_2_1_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE))
						.addComponent(textField_NombreCliente, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addGap(3)
							.addComponent(lblNewLabel_3_1_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE))
						.addComponent(textField_TelefonoCliente, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addGap(3)
							.addComponent(lblNewLabel_4_1_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE))
						.addComponent(textField_CorreoCliente, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addGap(3)
							.addComponent(lblNewLabel_5_1_1, GroupLayout.PREFERRED_SIZE, 12, GroupLayout.PREFERRED_SIZE))
						.addComponent(textField_LicenciaCliente, GroupLayout.PREFERRED_SIZE, 18, GroupLayout.PREFERRED_SIZE))
					.addGap(27)
					.addComponent(btn_BuscarCliente, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(btn_RegistrarCliente, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(btn_ModificarDatosCliente, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(btn_EliminarCliente, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE))
		);
		panel_3.setLayout(gl_panel_3);
		
		JPanel Reporte_de_Reservaciones = new JPanel();
		Reporte_de_Reservaciones.setBorder(new EmptyBorder(15, 15, 15, 15));
		tabbedPane.addTab("Reporte de Reservaciones", null, Reporte_de_Reservaciones, null);
		Reporte_de_Reservaciones.setLayout(new BorderLayout(0, 0));
		
		JPanel Filtros = new JPanel();
		Reporte_de_Reservaciones.add(Filtros, BorderLayout.NORTH);
		FlowLayout fl_Filtros = new FlowLayout(FlowLayout.CENTER, 10, 5);
		Filtros.setLayout(fl_Filtros);
		
		JLabel lblNewLabel_3 = new JLabel("Filtro:");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.LEFT);
		Filtros.add(lblNewLabel_3);
		
		comboBox_FiltroFecha = new JComboBox();
		comboBox_FiltroFecha.setModel(new DefaultComboBoxModel(new String[] {"Día", "Semana", "Mes"}));
		Filtros.add(comboBox_FiltroFecha);
		
		JLabel lblNewLabel_4 = new JLabel("Fecha de Referencia:");
		Filtros.add(lblNewLabel_4);
		
		textField_FechaDeReferencia = new JTextField();
		Filtros.add(textField_FechaDeReferencia);
		textField_FechaDeReferencia.setColumns(10);
		
		btn_ImprimirReporte = new JButton("Imprimir Reporte");
		btn_ImprimirReporte.setFont(new Font("Tahoma", Font.BOLD, 10));
		Filtros.add(btn_ImprimirReporte);
		
		JPanel Reporte = new JPanel();
		Reporte_de_Reservaciones.add(Reporte, BorderLayout.CENTER);
		Reporte.setLayout(new BorderLayout(0, 5));
		
		JPanel Resumen = new JPanel();
		Reporte.add(Resumen, BorderLayout.NORTH);
		Resumen.setLayout(new GridLayout(2, 3, 8, 0));
		
		JLabel lblNewLabel_5 = new JLabel("Total Reservaciones");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.CENTER);
		Resumen.add(lblNewLabel_5);
		
		JLabel lblNewLabel_8 = new JLabel("Vehículos Rentados");
		lblNewLabel_8.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.CENTER);
		Resumen.add(lblNewLabel_8);
		
		JLabel lblNewLabel_7 = new JLabel("Ingresos Totales");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.CENTER);
		Resumen.add(lblNewLabel_7);
		
		textField_TotalReservaciones = new JTextField();
		textField_TotalReservaciones.setHorizontalAlignment(SwingConstants.CENTER);
		textField_TotalReservaciones.setEditable(false);
		Resumen.add(textField_TotalReservaciones);
		textField_TotalReservaciones.setColumns(10);

		textField_VehículosRentados = new JTextField();
		textField_VehículosRentados.setHorizontalAlignment(SwingConstants.CENTER);
		textField_VehículosRentados.setEditable(false);
		Resumen.add(textField_VehículosRentados);
		textField_VehículosRentados.setColumns(10);

		textField_IngresosTotales = new JTextField();
		textField_IngresosTotales.setHorizontalAlignment(SwingConstants.CENTER);
		textField_IngresosTotales.setEditable(false);
		Resumen.add(textField_IngresosTotales);
		textField_IngresosTotales.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		Reporte.add(scrollPane, BorderLayout.CENTER);
		
		table_2 = new JTable();
			table_2.setModel(new DefaultTableModel(
   			new Object[][] {},
    		new String[] { "ID Renta", "Cliente", "Veh\u00EDculo", "Placa", "D\u00EDas", "Seguro", "Fecha de Inicio", "Costo", "Estatus" }
			) {
   			 @Override
   			 public boolean isCellEditable(int row, int column) {
       		 return false;
   			 }
		});
		scrollPane.setViewportView(table_2);
	}
	public JTextField getTextField_IdCliente() {
		return textField_IdCliente;
	}
	public JTextField getTextField_NombreCliente() {
		return textField_NombreCliente;
	}
	public JTextField getTextField_TelefonoCliente() {
		return textField_TelefonoCliente;
	}
	public JTextField getTextField_CorreoCliente() {
		return textField_CorreoCliente;
	}
	public JTextField getTextField_LicenciaCliente() {
		return textField_LicenciaCliente;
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
	
	public JButton getBtn_BuscarVehiculo() {
		return btn_BuscarVehiculo;
	}

	public JButton getBtn_RegistrarVehículo() {
		return btn_RegistrarVehículo;
	}

	public JButton getBtn_ModificarDatosVehículo() {
		return btn_ModificarDatosVehículo;
	}

	public JButton getBtn_EliminarVehiculo() {
		return btn_EliminarVehiculo;
	}

	public JButton getBtn_Buscar() {
		return btn_Buscar;
	}

	public JButton getBtn_GuardarCambios() {
		return btn_GuardarCambios;
	}

	public JButton getBtn_CancelarReservacion() {
		return btn_CancelarReservacion;
	}

	public JButton getBtn_BuscarCliente() {
		return btn_BuscarCliente;
	}

	public JButton getBtn_RegistrarCliente() {
		return btn_RegistrarCliente;
	}

	public JButton getBtn_ModificarDatosCliente() {
		return btn_ModificarDatosCliente;
	}

	public JButton getBtn_EliminarCliente() {
		return btn_EliminarCliente;
	}

	public JButton getBtn_ImprimirReporte() {
		return btn_ImprimirReporte;
	}
	
	public JTable getTable() {
		return table;
	}
	
	public JTable getTable_1() {
		return table_1;
	}
	
	public JTable getTable_2() {
		return table_2;
	}
	
	public JComboBox getComboBox_FiltroFecha() {
		return comboBox_FiltroFecha;
	}
	
	public JComboBox getComboBox_Categoria() {
		return comboBox_Categoria;
	}
	
	public JComboBox getComboBox_Vehiculo() {
		return comboBox_Vehiculo;
	}
	
	public JComboBox getComboBox_Filtro() {
		return comboBox_Filtro;
	}
	
	public JCheckBox getChckbx_Basico() {
		return chckbx_Basico;
	}
	
	public JCheckBox getChckbx_Amplio() {
		return chckbx_Amplio;
	}
	
	public JTextField getTextField_FechaDeReferencia() {
		return textField_FechaDeReferencia;
	}
	
	public JTextField getTextField_TotalReservaciones() {
		return textField_TotalReservaciones;
	}
	
	public JTextField getTextField_VehículosRentados() {
		return textField_VehículosRentados;
	}
	
	public JTextField getTextField_IngresosTotales() {
		return textField_IngresosTotales;
	}
	
}
