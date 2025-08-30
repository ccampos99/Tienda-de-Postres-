package cibertec;

import java.awt.BorderLayout; 
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;


import cibertec.Tienda;

import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ConfigurarObsequios extends JDialog {
	private JTextField txtTipoObsequio;
	private JTextField txtUnidades5;
	private JTextField txtUnidades10;
	private JTextField txtUnidades11aMas;

	String obsequio="";
	int obsequio1=0;
	int obsequio2=0;
	int obsequio3=0;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ConfigurarObsequios dialog = new ConfigurarObsequios();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ConfigurarObsequios() {
		setTitle("Configurar Obsequios");
		setBounds(100, 100, 457, 190);
		getContentPane().setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("Tipo de Obsequio");
			lblNewLabel.setBounds(10, 11, 162, 14);
			getContentPane().add(lblNewLabel);
		}
		{
			JLabel lblNewLabel_2 = new JLabel("6 a 10 unidades");
			lblNewLabel_2.setBounds(10, 77, 162, 14);
			getContentPane().add(lblNewLabel_2);
		}
		{
			JLabel lblNewLabel_3 = new JLabel("11 a m\u00E1s unidades");
			lblNewLabel_3.setBounds(10, 111, 162, 14);
			getContentPane().add(lblNewLabel_3);
		}
		{
			txtTipoObsequio = new JTextField();
			txtTipoObsequio.setBounds(140, 8, 167, 20);
			getContentPane().add(txtTipoObsequio);
			txtTipoObsequio.setColumns(10);
		}
		{
			txtUnidades5 = new JTextField();
			txtUnidades5.setBounds(140, 36, 167, 20);
			getContentPane().add(txtUnidades5);
			txtUnidades5.setColumns(10);
		}
		{
			txtUnidades10 = new JTextField();
			txtUnidades10.setBounds(140, 74, 167, 20);
			getContentPane().add(txtUnidades10);
			txtUnidades10.setColumns(10);
		}
		{
			txtUnidades11aMas = new JTextField();
			txtUnidades11aMas.setBounds(140, 108, 167, 20);
			getContentPane().add(txtUnidades11aMas);
			txtUnidades11aMas.setColumns(10);
		}
		{
			JButton btnAceptar = new JButton("Aceptar");
			btnAceptar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					actionPerformedBtnAceptar(e);
				}
			});
			btnAceptar.setBounds(329, 11, 89, 23);
			getContentPane().add(btnAceptar);
		}
		{
			JButton btnCancelar = new JButton("Cancelar");
			btnCancelar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					actionPerformedBtnCancelar(e);
				}
			});
			btnCancelar.setBounds(329, 45, 89, 23);
			getContentPane().add(btnCancelar);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("1 a 5 unidades");
			lblNewLabel_1.setBounds(10, 42, 162, 14);
			getContentPane().add(lblNewLabel_1);
		}
		
		{
			txtTipoObsequio.setText("" + Tienda.obsequio);
			txtUnidades5.setText("" + Tienda.Cantidad_Obsequio1);
			txtUnidades10.setText("" + Tienda.Cantidad_Obsequio2);
			txtUnidades11aMas.setText("" + Tienda.Cantidad_Obsequio3);
		}
		
	}

	protected void actionPerformedBtnAceptar(ActionEvent e) {
		
		String obsequio=TipoObsequio();
		int obsequio1=ObsequioCant1();
		int obsequio2=ObsequioCant2();
		int obsequio3=ObsequioCant3();
		MostrarResultado();
		dispose();
		
	}
	
	String  TipoObsequio() {
		return txtTipoObsequio.getText(); 
	}
	int ObsequioCant1() {
		return Integer.parseInt(txtUnidades5.getText());
	}
	int ObsequioCant2() {
		return Integer.parseInt(txtUnidades10.getText());
	}
	int ObsequioCant3() {
		return Integer.parseInt(txtUnidades11aMas.getText());
	}
	void MostrarResultado() {
		txtTipoObsequio.setText(Tienda.obsequio+"");
		txtUnidades5.setText(Tienda.Cantidad_Obsequio1+"");
		txtUnidades10.setText(Tienda.Cantidad_Obsequio2+"");
		txtUnidades11aMas.setText(Tienda.Cantidad_Obsequio3+"");
	}
	
	protected void actionPerformedBtnCancelar(ActionEvent e) {
		
		dispose();
		
	}
}