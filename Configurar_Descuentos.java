package cibertec;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Configurar_Descuentos extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	double porcentaje1;
	double porcentaje2;
	double porcentaje3;
	double porcentaje4;
	private JTextField txtporcentaje1;
	private JTextField txtporcentaje2;
	private JTextField txtporcentaje3;
	private JTextField txtporcentaje4;
	private JButton btnAceptar;
	private JButton btnCancelar;
	    

	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Configurar_Descuentos dialog = new Configurar_Descuentos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Configurar_Descuentos() {
		setBounds(100, 100, 483, 238);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("1 a 5 unidades:");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblNewLabel.setBounds(46, 31, 107, 13);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblA = new JLabel("6 a 10 unidades:");
			lblA.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblA.setBounds(46, 68, 107, 13);
			contentPanel.add(lblA);
		}
		{
			JLabel lblA_1 = new JLabel("11 a 15 unidades:");
			lblA_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblA_1.setBounds(46, 102, 121, 13);
			contentPanel.add(lblA_1);
		}
		{
			JLabel lblMsDe = new JLabel(" M\u00E1s de 15 unidades:");
			lblMsDe.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblMsDe.setBounds(31, 138, 136, 13);
			contentPanel.add(lblMsDe);
		}
		{
			txtporcentaje1 = new JTextField();
			txtporcentaje1.setBounds(187, 30, 96, 19);
			contentPanel.add(txtporcentaje1);
			txtporcentaje1.setColumns(10);
		}
		{
			txtporcentaje2 = new JTextField();
			txtporcentaje2.setColumns(10);
			txtporcentaje2.setBounds(187, 67, 96, 19);
			contentPanel.add(txtporcentaje2);
		}
		{
			txtporcentaje3 = new JTextField();
			txtporcentaje3.setColumns(10);
			txtporcentaje3.setBounds(187, 101, 96, 19);
			contentPanel.add(txtporcentaje3);
		}
		{
			txtporcentaje4 = new JTextField();
			txtporcentaje4.setColumns(10);
			txtporcentaje4.setBounds(187, 137, 96, 19);
			contentPanel.add(txtporcentaje4);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("%");
			lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblNewLabel_1.setBounds(293, 31, 23, 13);
			contentPanel.add(lblNewLabel_1);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("%");
			lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblNewLabel_1.setBounds(293, 70, 23, 13);
			contentPanel.add(lblNewLabel_1);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("%");
			lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblNewLabel_1.setBounds(293, 104, 23, 13);
			contentPanel.add(lblNewLabel_1);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("%");
			lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblNewLabel_1.setBounds(293, 140, 23, 13);
			contentPanel.add(lblNewLabel_1);
		}
		{
			btnAceptar = new JButton("Aceptar");
			btnAceptar.addActionListener(this);
			btnAceptar.setFont(new Font("Tahoma", Font.PLAIN, 14));
			btnAceptar.setBounds(348, 66, 85, 21);
			contentPanel.add(btnAceptar);
		}
		{
			btnCancelar = new JButton("Cancelar");
			btnCancelar.addActionListener(this);
			btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
			btnCancelar.setBounds(348, 100, 85, 21);
			contentPanel.add(btnCancelar);
		}
		{	
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
		}
		{
			txtporcentaje1.setText(Tienda.porcentaje1+"");
			txtporcentaje2.setText(Tienda.porcentaje2+"");
			txtporcentaje3.setText(Tienda.porcentaje3+"");
			txtporcentaje4.setText(Tienda.porcentaje4+"");
		}
		
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCancelar) {
			actionPerformedBtnCancelar(e);
			
		}
		if (e.getSource() == btnAceptar) {
			actionPerformedBtnAceptar(e);
		}
	}
	protected void actionPerformedBtnAceptar(ActionEvent e) {
		
		porcentaje1=damePocentaje1();
		porcentaje2=damePocentaje2();
		porcentaje3=damePocentaje3();	
		porcentaje4=damePocentaje4();
		cargarDescuentos();
		dispose();
		
	}
	protected void actionPerformedBtnCancelar(ActionEvent e) {
		dispose();
	}
	
	double damePocentaje1() {
		
		return Double.parseDouble(txtporcentaje1.getText())*100;
		
	}
	double damePocentaje2() {
		
		return Double.parseDouble(txtporcentaje2.getText())*100;
		
	}
	double damePocentaje3() {
		
		return Double.parseDouble(txtporcentaje3.getText())*100;
		
	}
	double damePocentaje4() {
		
		return Double.parseDouble(txtporcentaje4.getText())*100;
		
	}
	
	
	void cargarDescuentos() {
        
        txtporcentaje1.setText(String.valueOf(porcentaje1));
		txtporcentaje2.setText(String.valueOf(porcentaje2));
		txtporcentaje3.setText(String.valueOf(porcentaje3));
		txtporcentaje4.setText(String.valueOf(porcentaje4));
	
	}
	
}