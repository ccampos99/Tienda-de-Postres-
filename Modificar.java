package cibertec;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;

public class Modificar extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private JLabel lblNewLabel;
    private JLabel lblPrecios;
    private JLabel lblAnchocm;
    private JLabel lblLargocm;
    private JLabel lblEspesorml;
    private JLabel lblContenido;
    private JComboBox<String> cboPostres;
    private JTextField txtPrecio;
    private JTextField txtDiametro;
    private JTextField txtPeso;
    private JTextField txtCalorias;
    private JTextField txtContenido;
    private JButton btnCerrar;
    private JButton btnGrabar;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        try {
            Modificar dialog = new Modificar();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Create the dialog.
     */
    public Modificar() {
        setBounds(100, 100, 432, 260);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        lblNewLabel = new JLabel("Modelo:");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblNewLabel.setBounds(34, 22, 51, 19);
        contentPanel.add(lblNewLabel);

        lblPrecios = new JLabel("Precio (S/)");
        lblPrecios.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblPrecios.setBounds(34, 51, 63, 19);
        contentPanel.add(lblPrecios);

        lblAnchocm = new JLabel("Diametro (cm)");
        lblAnchocm.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblAnchocm.setBounds(34, 87, 92, 19);
        contentPanel.add(lblAnchocm);

        lblLargocm = new JLabel("Peso (gr)");
        lblLargocm.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblLargocm.setBounds(34, 116, 63, 19);
        contentPanel.add(lblLargocm);

        lblEspesorml = new JLabel("Calorias (kcal)");
        lblEspesorml.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblEspesorml.setBounds(34, 145, 83, 19);
        contentPanel.add(lblEspesorml);

        lblContenido = new JLabel("Contenido");
        lblContenido.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblContenido.setBounds(34, 178, 83, 19);
        contentPanel.add(lblContenido);

        cboPostres = new JComboBox<>();
        cboPostres.setFont(new Font("Tahoma", Font.PLAIN, 12));
        cboPostres.setModel(new DefaultComboBoxModel(new String[] {"Cheesecake de Fresas", "Cheesecake de Maracuya", "Cheesecake de Reeses", "Cheesecake de Arandanos", "Cheesecake de Mango"}));
        cboPostres.setBounds(127, 21, 143, 21);
        contentPanel.add(cboPostres);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(127, 52, 143, 19);
        contentPanel.add(txtPrecio);
        txtPrecio.setColumns(10);

        txtDiametro = new JTextField();
        txtDiametro.setColumns(10);
        txtDiametro.setBounds(127, 88, 143, 19);
        contentPanel.add(txtDiametro);

        txtPeso = new JTextField();
        txtPeso.setColumns(10);
        txtPeso.setBounds(127, 117, 143, 19);
        contentPanel.add(txtPeso);

        txtCalorias = new JTextField();
        txtCalorias.setColumns(10);
        txtCalorias.setBounds(127, 146, 143, 19);
        contentPanel.add(txtCalorias);

        txtContenido = new JTextField();
        txtContenido.setColumns(10);
        txtContenido.setBounds(127, 179, 143, 19);
        contentPanel.add(txtContenido);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 13));
        btnCerrar.setBounds(296, 22, 92, 21);
        contentPanel.add(btnCerrar);

        btnGrabar = new JButton("Grabar");
        btnGrabar.setFont(new Font("Tahoma", Font.PLAIN, 13));
        btnGrabar.setBounds(296, 51, 92, 21);
        contentPanel.add(btnGrabar);

        // Asignar ActionListener al JComboBox
        cboPostres.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actionPerformedCboPostre(e);
            }
        });

        // Asignar ActionListener al botón Grabar
        btnGrabar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Guardar los cambios efectuados
                guardarCambios();
            }
        });

        // Asignar ActionListener al botón Cerrar
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Cerrar la caja de diálogo
                dispose();
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowOpened(WindowEvent e) {
                // Mostrar los datos del primer postre al abrir la caja de diálogo
                String primerPostre = (String) cboPostres.getItemAt(1);
                mostrarDatosPostre(primerPostre);
            }
        });

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);
    }

    protected void actionPerformedCboPostre(ActionEvent e) {
        String postre = damePostre();
        mostrarDatosPostre(postre);
    }

    String damePostre() {
        return (String) cboPostres.getSelectedItem();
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

    int determinarDiametroPostre(String postre) {
        int medida = 0;

        if (postre.equalsIgnoreCase("Cheesecake de Fresas")) {
            medida = 30;
        } else if (postre.equalsIgnoreCase("Cheesecake de Maracuya")) {
            medida = 32;
        } else if (postre.equalsIgnoreCase("Cheesecake de Reeses")) {
            medida = 25;
        } else if (postre.equalsIgnoreCase("Cheesecake de Arandanos")) {
            medida = 35;
        } else if (postre.equalsIgnoreCase("Cheesecake de Mango")) {
            medida = 33;
        } else if (postre.equalsIgnoreCase("Cheesecake de Frambuesa")) {
            medida = 34;
        }

        return medida;
    }

    double determinarPesoPostre(String postre) {
        double masa = 0;

        if (postre.equalsIgnoreCase("Cheesecake de Fresas")) {
            masa = 1200;
        } else if (postre.equalsIgnoreCase("Cheesecake de Maracuya")) {
            masa = 1250;
        } else if (postre.equalsIgnoreCase("Cheesecake de Reeses")) {
            masa = 1300;
        } else if (postre.equalsIgnoreCase("Cheesecake de Arandanos")) {
            masa = 1260;
        } else if (postre.equalsIgnoreCase("Cheesecake de Mango")) {
            masa = 1230;
        } else if (postre.equalsIgnoreCase("Cheesecake de Frambuesa")) {
            masa = 1550;
        }

        return masa;
    }

    double determinarCaloriasPostre(String postre) {
        double energia = 0;

        if (postre.equalsIgnoreCase("Cheesecake de Fresas")) {
            energia = 230;
        } else if (postre.equalsIgnoreCase("Cheesecake de Maracuya")) {
            energia = 245;
        } else if (postre.equalsIgnoreCase("Cheesecake de Reeses")) {
            energia = 479;
        } else if (postre.equalsIgnoreCase("Cheesecake de Arandanos")) {
            energia = 137;
        } else if (postre.equalsIgnoreCase("Cheesecake de Mango")) {
            energia = 90;
        } else if (postre.equalsIgnoreCase("Cheesecake de Frambuesa")) {
            energia = 220;
        }

        return energia;
    }

    int determinarContenidoPostre(String postre) {
        int raciones = 0;

        if (postre.equalsIgnoreCase("Cheesecake de Fresas")) {
            raciones = 10;
        } else if (postre.equalsIgnoreCase("Cheesecake de Maracuya")) {
            raciones = 12;
        } else if (postre.equalsIgnoreCase("Cheesecake de Reeses")) {
            raciones = 8;
        } else if (postre.equalsIgnoreCase("Cheesecake de Arandanos")) {
            raciones = 15;
        } else if (postre.equalsIgnoreCase("Cheesecake de Mango")) {
            raciones = 12;
        } else if (postre.equalsIgnoreCase("Cheesecake de Frambuesa")) {
            raciones = 15;
        }

        return raciones;
    }

    void mostrarDatosPostre(String postre) {
        double precio = asignarPrecio(postre);
        int diametro = determinarDiametroPostre(postre);
        double peso = determinarPesoPostre(postre);
        double calorias = determinarCaloriasPostre(postre);
        int contenido = determinarContenidoPostre(postre);

        txtPrecio.setText(Double.toString(precio));
        txtDiametro.setText(Integer.toString(diametro));
        txtPeso.setText(Double.toString(peso));
        txtCalorias.setText(Double.toString(calorias));
        txtContenido.setText(Integer.toString(contenido));
    }

    void guardarCambios() {
        String postre = damePostre();
        double precio = Double.parseDouble(txtPrecio.getText());
        int diametro = Integer.parseInt(txtDiametro.getText());
        double peso = Double.parseDouble(txtPeso.getText());
        double calorias = Double.parseDouble(txtCalorias.getText());
        int contenido = Integer.parseInt(txtContenido.getText());

        // Aquí puedes hacer lo necesario para guardar los cambios, como actualizar la base de datos o
        // almacenar los valores en variables para su posterior procesamiento.

     
        txtPrecio.setText("Precio: " + precio);
        txtDiametro.setText("Diametro: " + diametro);
        txtPeso.setText("Peso: " + peso);
        txtCalorias.setText("Calorias: " + calorias);
        txtContenido.setText("Contenido: " + contenido);
        
    }
}

