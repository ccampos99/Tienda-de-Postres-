package cibertec;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;

public class GenerarReportes extends JDialog {
	
	int cantidadCajas = Tienda.cantidadOptima - Vender.cantidad0;
	int cantidadCajas1 = Tienda.cantidadOptima1 - Vender.cantidad1;
	int cantidadCajas2 = Tienda.cantidadOptima2 - Vender.cantidad2;
	int cantidadCajas3 = Tienda.cantidadOptima3 - Vender.cantidad3;
	int cantidadCajas4 = Tienda.cantidadOptima4 - Vender.cantidad4;
	int cantidadCajas5 = Tienda.cantidadOptima5 - Vender.cantidad5;
	
        
	int cantidadCajasF, cantidadCajasF1, cantidadCajasF2, cantidadCajasF3, cantidadCajasF4, cantidadCajasF5;
	double menorFinal, mayorFinal, comparacionF, comparacionF1, comparacionF2, comparacionF3, comparacionF4,comparacionF5;
	

	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JComboBox<String> cboReportes;
	private JButton btnCerrar;
	private JScrollPane scrollPane;
	private JTextArea txtResultados;

	/**
	 * Launch the application.
	 */
	
	public static void main(String[] args) {
		try {
			GenerarReportes dialog = new GenerarReportes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GenerarReportes() {
		setTitle("Generar Reportes");
		setBounds(100, 100, 589, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			lblNewLabel = new JLabel("Tipo de Reporte");
			lblNewLabel.setBounds(10, 29, 120, 14);
			contentPanel.add(lblNewLabel);
		}
		{
			cboReportes = new JComboBox<String>();
			cboReportes.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					actionPerformedCboReportes(e);
				}
			});
			cboReportes.setModel(new DefaultComboBoxModel(new String[] {"Ventas por modelo", "Comparación de precios con el precio promedio", "Comparación de cajas vendidas con la cantidad optima", "Estadistica sobre el precio"}));
			cboReportes.setBounds(110, 25, 335, 22);
			contentPanel.add(cboReportes);
		}
		{
			btnCerrar = new JButton("Cerrar");
			btnCerrar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					actionPerformedBtnCerrar(e);
				}
			});
			btnCerrar.setBounds(474, 25, 89, 23);
			contentPanel.add(btnCerrar);
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 66, 553, 184);
			contentPanel.add(scrollPane);
			{
				txtResultados = new JTextArea();
				scrollPane.setViewportView(txtResultados);
			}
		}
	}


    //Método para generar el reporte de todos los datos
	void Reportes() {
		String Reportes = (String)cboReportes.getSelectedItem();
		String Prom="", Prom1="", Prom2="", Prom3="", Prom4="", Prom5="", Comp="", Comp1="", Comp2="", Comp3="", Comp4="", Comp5="";
		
		 if (Tienda.comparacion < 0) {
				Prom = " más que el promedio";
				
				
		 }
				else if (Tienda.comparacion > 0) 
					Prom = " menos que el promedio";
			 	else
			 		Prom = "";
			 
			 
			 if (Tienda.comparacion1 < 0) {
				 Prom1 = " más que el promedio";
				 
				 
		}
			 	else if (Tienda.comparacion1 > 0) 
			 		Prom1 = " menos que el promedio";
			 	else
			 		Prom1 = "";
				 
			 
			 if (Tienda.comparacion2 < 0) {
				 Prom2 = " más que el promedio";
				 
				 		
		}
			 	else if (Tienda.comparacion2 > 0) 
			 		Prom2 = " menos que el promedio";
			 	else
			 		Prom2 = "";
				 
			 
			 if (Tienda.comparacion3 < 0) {
				 Prom3 = " más que el promedio";
				 
				 	
		}
				else if (Tienda.comparacion3 > 0)
					Prom3 = " menos que el promedio";
			 	else
			 		Prom3 = "";
				 
			 
			 if (Tienda.comparacion4 < 0) {
				 Prom4 = " más que el promedio";
				 
				 	
		}
				else if (Tienda.comparacion4 > 0)
					Prom4 = " menos que el promedio";
			 	else
			 		Prom4 = "";
			 
			 
			 if (Tienda.comparacion < 0)
				 comparacionF = Tienda.comparacion * (-1);
			 else
				 comparacionF = Tienda.comparacion;
			 
			 if (Tienda.comparacion1 < 0)
				 comparacionF1 = Tienda.comparacion1 * (-1);
			 else
				 comparacionF1 = Tienda.comparacion1;
			 
			 if (Tienda.comparacion2 < 0)
				 comparacionF2 = Tienda.comparacion2 * (-1);
			 else
				 comparacionF2 = Tienda.comparacion2;
			 
			 if (Tienda.comparacion3 < 0)
				 comparacionF3 = Tienda.comparacion3 * (-1);
			 else
				 comparacionF3 = Tienda.comparacion3;
			 
			 if (Tienda.comparacion4 < 0)
				 comparacionF4 = Tienda.comparacion4 * (-1);
			 else
				 comparacionF4 = Tienda.comparacion4;
				 
		
			 if (cantidadCajas < 0) {
					Comp = " más que la cantidad óptima";
					
					
			 }
					else if (cantidadCajas > 0)
						Comp = " menos que la cantidad óptima";
				 	else
				 		Comp = "";
				 
				 
				 if (cantidadCajas1 < 0) {
					 Comp1 = " más que la cantidad óptima";
					 
					 
			}
				 	else if (cantidadCajas1 > 0)
				 		Comp1 = " menos que la cantidad óptima";
				 	else
				 		Comp1 = "";
					 
				 
				 if (cantidadCajas2 < 0) {
					 Comp2 = " más que la cantidad óptima";
					 
					 		
			}
				 	else if (cantidadCajas2 > 0)
				 		Comp2 = " menos que la cantidad óptima";
				 	else
				 		Comp2 = "";
					 
				 
				 if (cantidadCajas3 < 0) {
					 Comp3 = " más que la cantidad óptima";
					 
					 	
			}
	 				else if (cantidadCajas3 > 0)
	 					Comp3 = " menos que la cantidad óptima";
				 	else
				 		Comp3 = "";
					 
				 
				 if (cantidadCajas4 < 0) {
					 Comp4 = " más que la cantidad óptima";
					 
					 	
			}
	 				else if (cantidadCajas4 > 0)
	 					Comp4 = " menos que la cantidad óptima";
				 	else
				 		Comp4 = "";
				 
				 
				 if (cantidadCajas < 0)
					 cantidadCajasF = cantidadCajas * (-1);
				 else
					 cantidadCajasF = cantidadCajas;
				 
				 if (cantidadCajas1 < 0)
					 cantidadCajasF1 = cantidadCajas1 * (-1);
				 else
					 cantidadCajasF1 = cantidadCajas1;
				 
				 if (cantidadCajas2 < 0)
					 cantidadCajasF2 = cantidadCajas2 * (-1);
				 else
					 cantidadCajasF2 = cantidadCajas2;
				 
				 if (cantidadCajas3 < 0)
					 cantidadCajasF3 = cantidadCajas3 * (-1);
				 else
					 cantidadCajasF3 = cantidadCajas3;
				 
				 if (cantidadCajas4 < 0)
					 cantidadCajasF4 = cantidadCajas4 * (-1);
				 else
					 cantidadCajasF4 = cantidadCajas4;
				 
				 if (cantidadCajas5 < 0)
					 cantidadCajasF5 = cantidadCajas5 * (-1);
				 else
					 cantidadCajasF5 = cantidadCajas5;
			 
				 
			if (Tienda.precio0 > Tienda.precio1 && Tienda.precio0 > Tienda.precio2 && Tienda.precio0 > Tienda.precio3 && Tienda.precio0 > Tienda.precio4) {
				mayorFinal = Tienda.precio0;
			}
			else if (Tienda.precio1 > Tienda.precio0 && Tienda.precio1 > Tienda.precio2 && Tienda.precio1 > Tienda.precio3 && Tienda.precio1 > Tienda.precio4)
				mayorFinal = Tienda.precio1;
			else if (Tienda.precio2 > Tienda.precio1 && Tienda.precio2 > Tienda.precio0 && Tienda.precio2 > Tienda.precio3 && Tienda.precio2 > Tienda.precio4)
				mayorFinal = Tienda.precio2;
			else if (Tienda.precio3 > Tienda.precio1 && Tienda.precio3 > Tienda.precio2 && Tienda.precio3 > Tienda.precio0 && Tienda.precio3 > Tienda.precio4)
				mayorFinal = Tienda.precio3;
			else if (Tienda.precio4 > Tienda.precio1 && Tienda.precio4 > Tienda.precio2 && Tienda.precio4 > Tienda.precio0 && Tienda.precio4 > Tienda.precio4)
				mayorFinal = Tienda.precio3;
			else
				mayorFinal = Tienda.precio5;
			
			
			if (Tienda.precio0 < Tienda.precio1 && Tienda.precio0 < Tienda.precio2 && Tienda.precio0 < Tienda.precio3 && Tienda.precio0 < Tienda.precio4) {
				menorFinal = Tienda.precio0;
			}
			else if (Tienda.precio1 < Tienda.precio0 && Tienda.precio1 < Tienda.precio2 && Tienda.precio1 < Tienda.precio3 && Tienda.precio1 < Tienda.precio4)
				menorFinal = Tienda.precio1;
			else if (Tienda.precio2 < Tienda.precio1 && Tienda.precio2 < Tienda.precio0 && Tienda.precio2 < Tienda.precio3 && Tienda.precio2 < Tienda.precio4)
				menorFinal = Tienda.precio2;
			else if (Tienda.precio3 < Tienda.precio1 && Tienda.precio3 < Tienda.precio2 && Tienda.precio3 < Tienda.precio0 && Tienda.precio3 < Tienda.precio4)
				menorFinal = Tienda.precio3;
			else
				menorFinal = Tienda.precio4;
		
		//Muestra todos los datos en la caja de texto
		switch (Reportes) {
			case "Ventas por modelo":
				txtResultados.setText("VENTAS POR MODELO"
						+ "\n"
						+ "\nModelo 			: Cheesecake de Fresas"
						+ "\nCantidad de ventas 		: "        + Vender.contador0 
						+ "\nCantidad de cajas vendidas 		: " + Vender.cantidad0
						+ "\nImporte total vendido		: S/." + String.format("%.2f",(Vender.cantidad0 * Tienda.precio0))
						+ "\nAporte a la cuota diaria 		: " + String.format("%.2f",(((Vender.cantidad0 * Tienda.precio0)/Tienda.CuotaDiaria))) +"%"
						+ "\n"
						+ "\nModelo 			: Cheesecake de Maracuya"
						+ "\nCantidad de ventas 		: " + Vender.contador1
						+ "\nCantidad de cajas vendidas 		: " + Vender.cantidad1
						+ "\nImporte total vendido 		: S/." + String.format("%.2f",(Vender.cantidad1 * Tienda.precio1))
						+ "\nAporte a la cuota diaria 		: " + String.format("%.2f",(((Vender.cantidad1 * Tienda.precio1)/Tienda.CuotaDiaria))) + "%"
						+ "\n"
						+ "\nModelo 			: Cheesecake de Reeses"
						+ "\nCantidad de ventas 		: " + Vender.contador2
						+ "\nCantidad de cajas vendidas 		: " + Vender.cantidad2
						+ "\nImporte total vendido 		: S/." + String.format("%.2f",(Vender.cantidad2 * Tienda.precio2))
						+ "\nAporte a la cuota diaria 		: " + String.format("%.2f",(((Vender.cantidad2 * Tienda.precio2)/Tienda.CuotaDiaria))) +"%"
						+ "\n"
						+ "\nModelo 			: Cheesecake de Arandanos"
						+ "\nCantidad de ventas 		: " + Vender.contador3
						+ "\nCantidad de cajas vendidas 		: " + Vender.cantidad3
						+ "\nImporte total vendido 		: S/." + String.format("%.2f",(Vender.cantidad3 * Tienda.precio3))
						+ "\nAporte a la cuota diaria 		: " + String.format("%.2f",(((Vender.cantidad3 * Tienda.precio3)/Tienda.CuotaDiaria))) + "%"
						+ "\n"
						+ "\nModelo 			: Cheesecake de Mango"
						+ "\nCantidad de ventas 		: " + Vender.contador4
						+ "\nCantidad de cajas vendidas 		: " + Vender.cantidad4
						+ "\nImporte total vendido 		: S/." + String.format("%.2f",(Vender.cantidad4 * Tienda.precio4))
						
						+ "\nModelo 			: Cheesecake de Frambuesa"
						+ "\nCantidad de ventas 		: " + Vender.contador5
						+ "\nCantidad de cajas vendidas 		: " + Vender.cantidad5
						+ "\nImporte total vendido 		: S/." + String.format("%.2f",(Vender.cantidad5 * Tienda.precio5))
						+ "\nAporte a la cuota diaria 		: " + String.format("%.2f",(((Vender.cantidad5 * Tienda.precio5)/Tienda.CuotaDiaria))) + "%"+ "\n Aporte a la cuota diaria 		: " + String.format("%.2f",(((Vender.cantidad5 * Tienda.precio5)/Tienda.CuotaDiaria))) + "%");
				break; 
				
			case "Comparación de precios con el precio promedio":
				txtResultados.append("COMPARACIÓN DE PRECIOS CON EL PRECIO PROMEDIO"
						+ "\nModelo 		: Cheesecake de Fresas"
						+ "\nPrecio 		: " + Tienda.precio0
						+ "\nPrecio promedio 	: "  + String.format("%.2f",Tienda.Promedio)
						+ "\nComparación 		: " + String.format("%.2f",comparacionF) + Prom
						+ "\n"
						+ "\nModelo 		: Cheesecake de Maracuya"
						+ "\nPrecio 		: " + Tienda.precio1
						+ "\nPrecio promedio 	: " + String.format("%.2f",Tienda.Promedio)
						+ "\nComparación 		: " + String.format("%.2f",comparacionF1) + Prom1
						+ "\n"
						+ "\nModelo 		: Cheesecake de Reeses"
						+ "\nPrecio 		: " + Tienda.precio2
						+ "\nPrecio promedio 	: " + String.format("%.2f",Tienda.Promedio)
						+ "\nComparación 		: " + String.format("%.2f",comparacionF2) + Prom2
						+ "\n"
						+ "\nModelo 		: Cheesecake de Arandanos"
						+ "\nPrecio 		: " + Tienda.precio3
						+ "\nPrecio promedio 	: " + String.format("%.2f",Tienda.Promedio)
						+ "\nComparación 		: " + String.format("%.2f",comparacionF3) + Prom3
						+ "\n"
						+ "\nModelo 		: Cheesecake de Mango"
						+ "\nPrecio 		: " + Tienda.precio4
						+ "\nPrecio promedio 	: "  + String.format("%.2f",Tienda.Promedio)
						+ "\nComparación 		: " + String.format("%.2f",comparacionF4) + Prom4
						+ "\n"
						+ "\nModelo 		: Cheesecake de Frambuesa"
						+ "\nPrecio 		: " + Tienda.precio5
						+ "\nPrecio promedio 	: "  + String.format("%.2f",Tienda.Promedio)
						+ "\nComparación 		: " + String.format("%.2f",comparacionF5) + Prom5);
				        
				
				break;
			case "Comparación de cajas vendidas con la cantidad optima":
				txtResultados.append("COMPARACIÓN DE CAJAS VENDIDAS CON LA CANTIDAD ÓPTIMA"
						+ "\n"
						+ "\nModelo 		: Cheesecake de Fresas"
						+ "\nCantidad de cajas vendidas 	: " + Vender.cantidad0
						+ "\nCantidad óptima 	: " + Tienda.cantidadOptima
						+ "\nComparación 		: " + cantidadCajasF + Comp
						+ "\n"
						+ "\nModelo 		: Cheesecake de Maracuya"
						+ "\nCantidad de cajas vendidas 	: " + Vender.cantidad1
						+ "\nCantidad óptima 	: " + Tienda.cantidadOptima
						+ "\nComparación 		: " + cantidadCajasF1 + Comp1
						+ "\n"
						+ "\nModelo 		: Cheesecake de Reeses"
						+ "\nCantidad de cajas vendidas 	: " + Vender.cantidad2
						+ "\nCantidad óptima 	: " + Tienda.cantidadOptima
						+ "\nComparación 		: " + cantidadCajasF2 + Comp2
						+ "\n"
						+ "\nModelo 		: Cheesecake de Arandanos"
						+ "\nCantidad de cajas vendidas 	: " + Vender.cantidad3
						+ "\nCantidad óptima 	: "  + Tienda.cantidadOptima
						+ "\nComparación 		: " + cantidadCajasF3 + Comp3
						+ "\n"
						+ "\nModelo 		: Cheesecake de Mango"
						+ "\nCantidad de cajas vendidas 	: " + Vender.cantidad4
						+ "\nCantidad óptima 	: " + Tienda.cantidadOptima
						+ "\nComparación 		: " + cantidadCajasF4 + Comp4
				        + "\n"
				        + "\nModelo 		: Cheesecake de Frambuesa"
				        + "\nCantidad de cajas vendidas 	: " + Vender.cantidad5
				        + "\nCantidad óptima 	: " + Tienda.cantidadOptima
				        + "\nComparación 		: " + cantidadCajasF5 + Comp5);
		
				break;
			case "Estadistica sobre el precio":
				txtResultados.setText("ESTADÍSTICA SOBRE EL PRECIO"
				        + "\n"	
						+ "\nPrecio promedio 	: S/." + String.format("%.2f",Tienda.Promedio)
						+ "\nPrecio mayor 		: S/." + mayorFinal
						+ "\nPrecio menor 		: S/." + menorFinal);

		}
	}
	
	//Salir de la pestaña
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
	
	//Mostrar el reporte
	protected void actionPerformedCboReportes(ActionEvent e) {
		Reportes();
		
	}
}
