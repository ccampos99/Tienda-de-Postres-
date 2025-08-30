package cibertec;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.AbstractButton;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Vender extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JComboBox cboModelo;
	private JButton btnVender;
	private JTextArea txtResultado;
	double ImportCompra = 0;
    double ImportDescuento = 0;
    double ImportPagar = 0;
    String Postre;
    double precio;
    int cantidadObsequio = 0;
    int Cantidad;
    double ImporteGeneral = 0;
    int contadorVentas = 0;
    private JButton btnCerrar;
    String MensajeDescuento;
    
    public static int contador0=0;
    public static int contador1=0;
    public static int contador2=0;
    public static int contador3=0;
    public static int contador4=0;
    public static int contador5=0;

    public static int cantidad0=0;
    public static int cantidad1=0;
    public static int cantidad2=0;
    public static int cantidad3=0;
    public static int cantidad4=0;
    public static int cantidad5=0;
    

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Vender dialog = new Vender();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Vender() {
		setBounds(100, 100, 421, 329);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("Modelo");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblNewLabel.setBounds(29, 24, 62, 13);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblPrecios = new JLabel("Precio (S/)");
			lblPrecios.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblPrecios.setBounds(29, 52, 67, 13);
			contentPanel.add(lblPrecios);
		}
		{
			JLabel lblCantidad = new JLabel("Cantidad");
			lblCantidad.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblCantidad.setBounds(29, 83, 62, 13);
			contentPanel.add(lblCantidad);
		}
		{
			txtPrecio = new JTextField();
			txtPrecio.setBounds(106, 51, 156, 19);
			contentPanel.add(txtPrecio);
			txtPrecio.setColumns(10);
		}
		{
			txtCantidad = new JTextField();
			txtCantidad.setColumns(10);
			txtCantidad.setBounds(106, 82, 156, 19);
			contentPanel.add(txtCantidad);
		}
		{
			cboModelo = new JComboBox();
			cboModelo.addActionListener(this);
			cboModelo.setFont(new Font("Tahoma", Font.PLAIN, 13));
			cboModelo.setModel(new DefaultComboBoxModel(new String[] {"Cheesecake de Fresas", "Cheesecake de Maracuya", "Cheesecake de Reeses", "Cheesecake de Arandanos", "Cheesecake de Mango", "Cheesecake de Frambuesa"}));
			cboModelo.setBounds(106, 22, 156, 21);
			contentPanel.add(cboModelo);
		}
		{
			btnVender = new JButton("Vender");
			btnVender.addActionListener(this);
			btnVender.setFont(new Font("Tahoma", Font.PLAIN, 13));
			btnVender.setBounds(284, 48, 85, 21);
			contentPanel.add(btnVender);
		}
		{
			btnCerrar = new JButton("Cerrar");
			btnCerrar.addActionListener(this);
			btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 13));
			btnCerrar.setBounds(284, 75, 85, 21);
			contentPanel.add(btnCerrar);
		}
		{
			JScrollPane scrollPane = new JScrollPane();
			scrollPane.setBounds(39, 106, 330, 176);
			contentPanel.add(scrollPane);
			{
				txtResultado = new JTextArea();
				scrollPane.setViewportView(txtResultado);
			}
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
		}
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
		if (e.getSource() == btnVender) {
			actionPerformedBtnVender(e);
		}
		if (e.getSource() == cboModelo) {
			actionPerformedCboModelo(e);
		}
	}
	protected void actionPerformedCboModelo(ActionEvent e) {
        Postre = damePostre();
        mostrarDatosPostre(Postre);
    }

    String damePostre() {
        return (String) cboModelo.getSelectedItem();
    }

    double asignarPrecio(String postre) {
        double monto = 0;

        if (postre.equalsIgnoreCase("Cheesecake de Fresas")) {
            monto = 20.50;
        } else if (postre.equalsIgnoreCase("Cheesecake de Maracuya")) {
            monto = 24.50;
        } else if (postre.equalsIgnoreCase("Cheesecake de Reeses")) {
            monto = 27.50;
        } else if (postre.equalsIgnoreCase("Cheesecake de Arandanos")) {
            monto = 40.90;
        } else if (postre.equalsIgnoreCase("Cheesecake de Mango")) {
            monto = 45.90;
        } else if (postre.equalsIgnoreCase("Cheesecake de Frambuesa")) {
            monto = 29.90;
        }

        return monto;
    }

    void mostrarDatosPostre(String postre) {
        precio = asignarPrecio(postre);
        txtPrecio.setText(Double.toString(precio));
    }

    void guardarCambios() {
        String Postre = damePostre();
        double precio = Double.parseDouble(txtPrecio.getText());
     
        txtPrecio.setText("Precio: " + precio);      
}
    protected void actionPerformedBtnVender(ActionEvent e) {
        
    	IngresaDatos();
    	CalculoImportCompra();
    	CalculoDescuento();
    	CalcularImportPagar();
    	CalcularObsequio();
    	Imprimir();
    	
    	
    	// Obtener la cantidad de la entrada de texto
        String cantidadStr = txtCantidad.getText();
        int cantidad = Integer.parseInt(cantidadStr);
        
        // Obtener el precio del postre seleccionado
        String precioStr = txtPrecio.getText();
        double precio = Double.parseDouble(precioStr);
        
        // Calcular el importe total de la venta
        ImportPagar = (cantidad * precio) - ImportDescuento;
        
        // Incrementar el contador de ventas
        contadorVentas++;
        
        // Acumular el importe total general
        ImporteGeneral += ImportPagar;
        
        // Verificar si se alcanzo el quinto modelo de cerAmicos
        if (contadorVentas % 5 == 0) {
        	
            // Calcular el porcentaje de la cuota diaria
            double porcentajeCuotaDiaria = (ImporteGeneral / Tienda.CuotaDiaria)* 100;
            
            // Construir el mensaje
            String importeTotalGeneralFormateado = String.format("%.2f", ImporteGeneral);
            String porcentajeCuotaDiariaFormateado = String.format("%.2f", porcentajeCuotaDiaria);
            String mensaje = "Numero de venta actual: " + contadorVentas + "\n"
                    + "Importe total general acumulado: " + importeTotalGeneralFormateado + "\n"
                    + "Porcentaje de la cuota diaria: " + porcentajeCuotaDiariaFormateado + "%";
            
            // Mostrar ventana de mensaje
            JOptionPane.showMessageDialog(null, mensaje, "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        }
            
          //Acumulador número de ventas 
            String Modelo = (String)cboModelo.getSelectedItem();
            int Cant=0;
            switch (Modelo) {
                case "Cheesecake de Fresas":
                    contador0++;
                    Cant = Integer.parseInt(txtCantidad.getText());
                    cantidad0 = cantidad0 + Cant;
                    break;
                case "Cheesecake de Maracuya":
                    contador1++;
                    Cant = Integer.parseInt(txtCantidad.getText());
                    cantidad1 = cantidad1 + Cant;
                    break;
                case "Cheesecake de Reeses":
                    contador2++;
                    Cant = Integer.parseInt(txtCantidad.getText());
                    cantidad2 = cantidad2 + Cant;
                    break;
                case "Cheesecake de Arandanos":
                    contador3++;
                    Cant = Integer.parseInt(txtCantidad.getText());
                    cantidad3 = cantidad3 + Cant;
                    break;
                case "Cheesecake de Mango":
                    contador4++;
                    Cant = Integer.parseInt(txtCantidad.getText());
                    cantidad4 = cantidad4 + Cant;
                    break;
                case "Cheesecake de Frambuesa":
                    contador5++;
                    Cant = Integer.parseInt(txtCantidad.getText());
                    cantidad5 = cantidad5 + Cant;
                    break;
            }
    	
        }
    
    
    void IngresaDatos(){
    Cantidad = Integer.parseInt(txtCantidad.getText().trim());
    }
    
    void CalculoImportCompra() {
    	ImportCompra = Cantidad * precio ;
    }
    
	
	void CalculoDescuento() {
	
	if (Cantidad <= 5) {
		
		ImportDescuento = ImportCompra * Tienda.porcentaje1 ;
		String ImportDescuentoFormateado = String.format("%.2f", ImportDescuento);
		MensajeDescuento = "Importe de Descuento \t: " + "S/.  " +ImportDescuentoFormateado ;
		
	}
	
	else if (Cantidad <= 10) {
		
		ImportDescuento = ImportCompra * Tienda.porcentaje2 ;
		String ImportDescuentoFormateado = String.format("%.2f", ImportDescuento);
		MensajeDescuento = "Importe de Descuento \t: " + "S/.  " + ImportDescuentoFormateado ;
		
	}
	
	else if (Cantidad <= 15) {
		
		ImportDescuento = ImportCompra * Tienda.porcentaje3 ;
		String ImportDescuentoFormateado = String.format("%.2f", ImportDescuento);
		MensajeDescuento = "Importe de Descuento \t: " + "S/.  " + ImportDescuentoFormateado ;
		
	}
	
	else if (Cantidad >= 15) {
		
		ImportDescuento = ImportCompra * Tienda.porcentaje4 ;
		String ImportDescuentoFormateado = String.format("%.2f", ImportDescuento);
		MensajeDescuento = "Importe de Descuento \t: " + "S/.  " + ImportDescuentoFormateado ;
		
	}
	
	else { 
		
		MensajeDescuento = "Ingrese un numero" ;
	}}
	
	
	void CalcularImportPagar() {
		
		ImportPagar = ImportCompra - ImportDescuento;
		
	}
	
	void CalcularObsequio() {
		
		if (Cantidad >= 5 && Cantidad <= 10 ) {
			 
			Tienda.obsequio = "Unidades Obsequiadas \t: " + Tienda.Cantidad_Obsequio1 ;
					
		}
		
		else if (Cantidad >= 10 && Cantidad <= 15 ) {
			
			Tienda.obsequio = "Unidades Obsequiadas \t: " + Tienda.Cantidad_Obsequio2 ;
			
		}
		
		else if (Cantidad > 15 ) {
			
			Tienda.obsequio = "Unidades Obsequiadas \t: " + Tienda.Cantidad_Obsequio3 ;
			
		}
		
		else {
			
			Tienda.obsequio = "Unidades Obsequiadas \t:   0" ;
		}
		
	}
	
	void Imprimir() {
		
		txtResultado.append("BOLETA DE VENTA" + "\n" + "\n");
		txtResultado.append("Tipo de Postre \t\t: " + Postre + "\n");
		txtResultado.append("Precio \t\t: " + "S/.  " + precio + "\n");
		txtResultado.append("Cantidad Adquirida \t: " + Cantidad +"\n");
		String ImportCompraFormateado = String.format("%.2f", ImportCompra);
		txtResultado.append("Importe de Compra \t: " + "S/.  " + ImportCompraFormateado + "\n");
		txtResultado.append(MensajeDescuento + "\n");
		String ImportPagarFormateado = String.format("%.2f", ImportPagar);
		txtResultado.append("Importe a Pagar \t: " + "S/.  " + ImportPagarFormateado + "\n");
		txtResultado.append("Tipo de Obsequio \t: " + Tienda.obsequio + "\n");
		txtResultado.append(Tienda.obsequio + "\n" + "\n" + "\n");
		txtResultado.append("---------------------------------------------------------------------------------------------" + "\n");
		
	}
    
    
    protected void actionPerformedBtnCerrar(ActionEvent e) {
        dispose();
    }
}



	
	
