package cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.UIManager;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tienda extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	
	
	// Datos minimos del primer postre
	public static String postre0 = "Cheesecake de Fresa" ;
	public static double precio0 = 20.5 ;
	public static double diametro0 = 30 ;
	public static String peso0 = "1200 gramos ";
	public static String calorias0 = "Contiene 230 kcal por porcion";
	public static String contenido0 = "Contiene diez unidades por caja";
	
	// Datos minimos del segundo postre
	public static String postre1 = "Cheesecake de Maracuya";
	public static double precio1 = 24.5;
	public static double diametro1 = 32 ;
	public static String peso1 = "1250 gramos ";
	public static String calorias1 = "Contiene 245 kcal por porcion";
	public static String contenido1 = "Contiene doce unidades por caja";
	
	// Datos minimos del tercer postre
	public static String postre2 = "Cheesecake de Reeses";
	public static double precio2 = 27.5;
	public static double diametro2 = 25 ;
	public static String peso2 = "1300 gramos ";
	public static String calorias2 = "Contiene 479 kcal por porcion";
	public static String contenido2 = "Contiene ocho unidades por caja";
	
	// Datos minimos del cuarto postre
	public static String postre3 = "Cheesecake de Arandanos";
	public static double precio3 = 40.9;
	public static double diametro3 = 35 ;
	public static String peso3 = "1260 gramos";
	public static String calorias3 = "Contiene 137 kcal por porcion";
	public static String contenido3 = "Contiene quince unidad por caja";
	
	// Datos minimos del quinto postre
	public static String postre4 = "Cheesecake de mango";
	public static double precio4 = 45.9;
	public static double diametro4 = 33;
	public static String peso4 = "1230 gramos";
	public static String calorias4 = "Contiene 90 kcal por porcion";
	public static String contenido4 = "Contiene doce unidad por caja";
	
	//Datos minimos del sexto postre
	public static String postre5 = "Cheesecake de Frambuesa";
	public static double precio5 = 29.90;
	public static double diametro5 = 34 ;
	public static String peso5 = "1550 gramos ";
	public static String calorias5 = "Contiene 220 kcal por porcion";
	public static String contenido5 = "Contiene quince unidades por caja";
	
	// Porcentajes de descuento
	public static double porcentaje1 = 0.075;
	public static double porcentaje2 = 0.10;
	public static double porcentaje3 = 0.125;
	public static double porcentaje4 = 0.15;
	
	// Cantidad optima de postres vendidos
	public static int cantidadOptima = 10;
    public static int cantidadOptima1 = 15;
    public static int cantidadOptima2 = 12;
    public static int cantidadOptima3 = 8;
    public static int cantidadOptima4 = 5;
    public static int cantidadOptima5 = 9;
	
	//Cuota Diaria
	public static double CuotaDiaria=189.20;
	
	// Promedio
	public static double Promedio = (precio0 + precio1 + precio2 + precio3 + precio4 + precio5)/6;

    public static double comparacion = Promedio - precio0;
    public static double comparacion1 = Promedio - precio1;
    public static double comparacion2 = Promedio - precio2;
    public static double comparacion3 = Promedio - precio3;
    public static double comparacion4 = Promedio - precio4;
    public static double comparacion5 = Promedio - precio5;

    public static double comparacion00 = Promedio - precio0;
    public static double comparacion01 = Promedio - precio1;
    public static double comparacion02 = Promedio - precio2;
    public static double comparacion03 = Promedio - precio3;
    public static double comparacion04 = Promedio - precio4;
    public static double comparacion05 = Promedio - precio5;
	
	
	// Cantidad mïnima de postres adquiridos para acceder al obsequio
	public static int cantidadMinimaObsequiable = 3;
		
	// Obsequio por cantidad mïnima de postres adquiridos
	public static String obsequio = "1 Vaso Grande de Capuccino";
	public static int Cantidad_Obsequio1=3;
	public static int Cantidad_Obsequio2=5;
	public static int Cantidad_Obsequio3=8;
	
	// Numero de cliente que recibe el premio sorpresa
	public static int numeroClienteSorpresa = 5;
	
	// Premio sorpresa
	public static String premioSorpresa = "1 Torta de chocolate & Waffless";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		}
		catch (Throwable e) {
			e.printStackTrace();
		}
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tienda frame = new Tienda();
					frame.setVisible(true);
				}
				catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Tienda() {
		setTitle("Tienda 1.0");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 762, 465);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	}

public void actionPerformed(ActionEvent e) {
		
	}
}
