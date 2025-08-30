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

public class ConfigurarCuota_Diaria extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtCuotaDiaria;
	private JButton btnAceptar;
	private JButton btnCerrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ConfigurarCuota_Diaria dialog = new ConfigurarCuota_Diaria();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ConfigurarCuota_Diaria() {
		setBounds(100, 100, 492, 144);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblCantidadptimaDe = new JLabel("Cuota diaria esperada (S/)");
			lblCantidadptimaDe.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblCantidadptimaDe.setBounds(30, 50, 183, 13);
			contentPanel.add(lblCantidadptimaDe);
		}
		{
			txtCuotaDiaria = new JTextField();
			txtCuotaDiaria.setColumns(10);
			txtCuotaDiaria.setBounds(223, 49, 96, 19);
			contentPanel.add(txtCuotaDiaria);
		}
		{
			btnAceptar = new JButton("Aceptar");
			btnAceptar.addActionListener(this);
			btnAceptar.setFont(new Font("Tahoma", Font.PLAIN, 14));
			btnAceptar.setBounds(355, 31, 85, 21);
			contentPanel.add(btnAceptar);
		}
		{
			btnCerrar = new JButton("Cerrar");
			btnCerrar.addActionListener(this);
			btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
			btnCerrar.setBounds(355, 58, 85, 21);
			contentPanel.add(btnCerrar);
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
		if (e.getSource() == btnAceptar) {
			actionPerformedBtnAceptar(e);
		}
	}
	protected void actionPerformedBtnAceptar(ActionEvent e) {
		double nuevaCuotaDiaria = Double.parseDouble(txtCuotaDiaria.getText());
        Tienda.CuotaDiaria = nuevaCuotaDiaria;
        dispose();
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
}
