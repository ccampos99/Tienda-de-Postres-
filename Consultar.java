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
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.ActionEvent;

public class Consultar extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtContenido;
	private JTextField txtCalorias;
	private JTextField txtPeso;
	private JTextField txtDiametro;
	private JTextField txtPrecio;
	private JComboBox cboPostre;
	private JButton cancelButton;



	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Consultar dialog = new Consultar();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Consultar() {
		setBounds(100, 100, 382, 382);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("CONSULTAR");
			lblNewLabel.setFont(new Font("Verdana", Font.PLAIN, 14));
			lblNewLabel.setBounds(132, 21, 99, 13);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblPostre = new JLabel("Postre:");
			lblPostre.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblPostre.setBounds(47, 62, 64, 13);
			contentPanel.add(lblPostre);
		}
		{
			JLabel lblNewLabel = new JLabel("Precio (S/):");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabel.setBounds(47, 108, 64, 13);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblNewLabel = new JLabel("Diametro (cm):");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabel.setBounds(47, 148, 99, 13);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblNewLabel = new JLabel("Peso (gr):");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabel.setBounds(47, 190, 64, 13);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblConsultar = new JLabel("Calorias (kcal):");
			lblConsultar.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblConsultar.setBounds(47, 232, 81, 13);
			contentPanel.add(lblConsultar);
		}
		{
			JLabel lblContenido = new JLabel("Contenido:");
			lblContenido.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblContenido.setBounds(47, 268, 64, 13);
			contentPanel.add(lblContenido);
		}
		{
			txtContenido = new JTextField();
			txtContenido.setEditable(false);
			txtContenido.setBounds(159, 266, 149, 19);
			contentPanel.add(txtContenido);
			txtContenido.setColumns(10);
		}
		{
			txtCalorias = new JTextField();
			txtCalorias.setEditable(false);
			txtCalorias.setBounds(159, 230, 149, 19);
			contentPanel.add(txtCalorias);
			txtCalorias.setColumns(10);
		}
		{
			txtPeso = new JTextField();
			txtPeso.setEditable(false);
			txtPeso.setBounds(159, 190, 149, 19);
			contentPanel.add(txtPeso);
			txtPeso.setColumns(10);
		}
		{
			txtDiametro = new JTextField();
			txtDiametro.setEditable(false);
			txtDiametro.setBounds(159, 146, 149, 19);
			contentPanel.add(txtDiametro);
			txtDiametro.setColumns(10);
		}
		{
			txtPrecio = new JTextField();
			txtPrecio.setEditable(false);
			txtPrecio.setBounds(159, 106, 149, 19);
			contentPanel.add(txtPrecio);
			txtPrecio.setColumns(10);
		}
		
		cboPostre = new JComboBox();
		cboPostre.addActionListener(this);
		cboPostre.setFont(new Font("Tahoma", Font.PLAIN, 13));
		cboPostre.setModel(new DefaultComboBoxModel(new String[] {"Cheesecake de Fresas", "Cheesecake de Maracuya", "Cheesecake de Frambuesa", "Cheesecake de Reeses", "Cheesecake de Arandanos", "Cheesecake de mango"}));
		cboPostre.setBounds(159, 59, 149, 21);
		contentPanel.add(cboPostre);
		
		addWindowListener(new WindowAdapter() {
		    public void windowOpened(WindowEvent e) {
		        String primerPostre = (String) cboPostre.getItemAt(1);
		        double primerPrecio = AsignarPrecio(primerPostre);
		        int primerDiametro = determinarDiametroPostre(primerPostre);
		        double primerPeso = determinarPesoPostres(primerPostre);
		        double primerCalorias = determinarCaloriasPostre(primerPostre);
		        int primerContenido = determinarContenidoPostres(primerPostre);

		        mostrarResultados(primerPrecio, primerDiametro, primerPeso, primerCalorias, primerContenido);
		    }
		});
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				cancelButton = new JButton("Cerrar");
				cancelButton.addActionListener(this);
				cancelButton.setFont(new Font("Tahoma", Font.PLAIN, 13));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == cancelButton) {
			actionPerformedCancelButton(e);
		}
		if (e.getSource() == cboPostre) {
			actionPerformedCboPostre(e);
		}
	}
	protected void actionPerformedCboPostre(ActionEvent e){	
    String postres=damePostres();
		
		double Precio = AsignarPrecio( postres);
				
		int Diametro=determinarDiametroPostre( postres);

		double Peso=determinarPesoPostres(postres);
				
		double Calorias=determinarCaloriasPostre(postres);
		
		int Contenido=determinarContenidoPostres(postres);
		
		mostrarResultados(Precio,Diametro,Peso,Calorias,Contenido);
	}
	
	String damePostres() {
		return (String) cboPostre.getSelectedItem();
	}
	
	
	double AsignarPrecio(String Postres) {
		
		double monto=0;
		
		if(Postres.equalsIgnoreCase("Cheesecake de Fresas")) {
			monto= 20.50;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Maracuya")) {
			monto= 24.50;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Reeses")) {
			monto= 27.50;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Arandanos")) {
			monto= 40.90;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Mango")) {
			monto= 45.90;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Frambuesa")) {
			monto= 29.90;
		}
		
		return monto;
	}
	
	
	int determinarDiametroPostre(String Postres) {
		
	int medida=0;
	
	if(Postres.equalsIgnoreCase("Cheesecake de Fresas")) {
		medida=  30;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Maracuya")) {
		medida= 32;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Reeses")) {
		medida=  25;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Arandanos")) {
		medida=  35;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Mango")) {
		medida=  33;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Frambuesa")) {
		medida= 34;
	}
	
	return medida;
	}
	
	double determinarPesoPostres(String Postres) {

		double masa=0;
		
		if(Postres.equalsIgnoreCase("Cheesecake de Fresas")) {
			masa=1200;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Maracuya")) {
			masa=1250;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Reeses")) {
			masa=1300;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Arandanos")) {
			masa=1260;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Mango")) {
			masa=1230;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Frambuesa")) {
			masa=1550;
		}
		
		return masa;
	}
	
	
	double determinarCaloriasPostre(String Postres) {
	
	double energia=0;	
		
	if(Postres.equalsIgnoreCase("Cheesecake de Fresas")) {
		energia=230;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Maracuya")) {
		energia=245;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Reeses")) {
		energia=479;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Arandanos")) {
		energia=137;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Mango")) {
		energia=90;
	}
	else if(Postres.equalsIgnoreCase("Cheesecake de Frambuesa")) {
		energia=220;
	}
	
	return energia;
	}
	
	int determinarContenidoPostres(String Postres) {
		
		int raciones=0;
		
		if(Postres.equalsIgnoreCase("Cheesecake de Fresas")) {
			raciones = 10;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Maracuya")) {
			raciones=12;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Reeses")) {
			raciones=8;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Arandanos")) {
			raciones=15;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Mango")) {
			raciones=12;
		}
		else if(Postres.equalsIgnoreCase("Cheesecake de Frambuesa")) {
			raciones=15;
		}
		return raciones;
	}
	
	
	void mostrarResultados(double Precio, double Diametro, double Peso, double Calorias, int Contenido) {
		
		txtPrecio.setText(Precio+" Soles.");
		
		txtDiametro.setText(Diametro+" CM");
		
		txtPeso.setText(Peso+" Kg");
		
		txtCalorias.setText(Calorias+" calorias");
		
		txtContenido.setText(Contenido+" raciones");
	}
  
	protected void actionPerformedCancelButton(ActionEvent e) {
		dispose();
	}
}

