package cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Listar extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JScrollPane scrollPane;
	private JTextArea txtResultado;
	private JButton btnCerrar;
	private JButton btnListar;
	String Postre;
	double Precio,Peso,Calorias;
	int Diametro,Contenido;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Listar frame = new Listar();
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
	public Listar() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 284);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 10, 388, 187);
		contentPane.add(scrollPane);
		
		txtResultado = new JTextArea();
		txtResultado.setEditable(false);
		txtResultado.setFont(new Font("Verdana", Font.PLAIN, 12));
		scrollPane.setViewportView(txtResultado);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(this);
		btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnCerrar.setBounds(127, 207, 85, 21);
		contentPane.add(btnCerrar);
		
		btnListar = new JButton("Listar");
		btnListar.addActionListener(this);
		btnListar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnListar.setBounds(223, 207, 85, 21);
		contentPane.add(btnListar);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnListar) {
			actionPerformedBtnListar(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
	protected void actionPerformedBtnListar(ActionEvent e) {
	
			txtResultado.setText("");
			txtResultado.append("LISTADO DE POSTRES"+"\n");
			txtResultado.append("                  "+"\n");
			txtResultado.append("Postre             :  "+"Cheesecake de Fresas"+" \n");
			txtResultado.append("Precio(S/)       :  "+"20.5"+ "\n");
			txtResultado.append("Diametro(cm) :  "+"30"+ "\n");
			txtResultado.append("Peso(gr)         :  "+"1200"+ "\n");
			txtResultado.append("Calorias(kcal)  :  "+"230 por porcion"+ "\n");
			txtResultado.append("Contenido       :  "+"10 raciones"+ "\n");
			txtResultado.append("                  "+"\n");
			txtResultado.append("Postre             :  "+"Cheesecake de Maracuya"+" \n");
			txtResultado.append("Precio(S/)       :  "+"24.5"+ "\n");
			txtResultado.append("Diametro(cm) :  "+"32"+ "\n");
			txtResultado.append("Peso(gr)         :  "+"1250"+ "\n");
			txtResultado.append("Calorias(kcal)  :  "+"245 por porcion"+ "\n");
			txtResultado.append("Contenido       :  "+"12 raciones"+ "\n");
			txtResultado.append("                  "+"\n");
			txtResultado.append("Postre             :  "+"Cheesecake de Reeses"+" \n");
			txtResultado.append("Precio(S/)       :  "+"27.5"+ "\n");
			txtResultado.append("Diametro(cm) :  "+"25"+ "\n");
			txtResultado.append("Peso(gr)         :  "+"1300"+ "\n");
			txtResultado.append("Calorias(kcal)  :  "+"479 por porcion"+ "\n");
			txtResultado.append("Contenido       :  "+"8 raciones"+ "\n");
			txtResultado.append("                  "+"\n");
			txtResultado.append("Postre             :  "+"Cheesecake de Arandanos"+" \n");
			txtResultado.append("Precio(S/)       :  "+"40.9"+ "\n");
			txtResultado.append("Diametro(cm) :  "+"35"+ "\n");
			txtResultado.append("Peso(gr)         :  "+"1260"+ "\n");
			txtResultado.append("Calorias(kcal)  :  "+"137 por porcion"+ "\n");
			txtResultado.append("Contenido       :  "+"15 raciones"+ "\n");
			txtResultado.append("                  "+"\n");
			txtResultado.append("Postre             :  "+"Cheesecake de Mango"+" \n");
			txtResultado.append("Precio(S/)       :  "+"45.9"+ "\n");
			txtResultado.append("Diametro(cm) :  "+"33"+ "\n");
			txtResultado.append("Peso(gr)         :  "+"1230"+ "\n");
			txtResultado.append("Calorias(kcal)  :  "+"90 por porcion"+ "\n");
			txtResultado.append("Contenido       :  "+"12 raciones"+ "\n");
			txtResultado.append("                  "+"\n");
			txtResultado.append("Postre             :  "+"Cheesecake de Frambuesa"+" \n");
			txtResultado.append("Precio(S/)       :  "+"29.9"+ "\n");
			txtResultado.append("Diametro(cm) :  "+"34"+ "\n");
			txtResultado.append("Peso(gr)         :  "+"1550"+ "\n");
			txtResultado.append("Calorias(kcal)  :  "+"220 por porcion"+ "\n");
			txtResultado.append("Contenido       :  "+"15 raciones"+ "\n");
	}
}
