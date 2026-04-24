package Aula11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import javax.swing.JButton;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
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
	public Tela() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 489, 401);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 108));
		contentPane.setForeground(new Color(255, 255, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblLanche = new JLabel("Batatinha: ");
		lblLanche.setForeground(new Color(0, 0, 0));
		lblLanche.setFont(new Font("Bernard MT Condensed", Font.PLAIN, 18));
		lblLanche.setBounds(10, 112, 114, 14);
		contentPane.add(lblLanche);
		
		JComboBox cmBoxLanche = new JComboBox();
		cmBoxLanche.setForeground(new Color(0, 0, 0));
		cmBoxLanche.setBackground(new Color(255, 255, 255));
		cmBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"", "Batata c/ KetChup e Maionese", "Batata c/ Cheddar e Bacon", "Batata c/ Requeijão e Bacon"}));
		cmBoxLanche.setBounds(95, 104, 235, 22);
		contentPane.add(cmBoxLanche);
		
		JLabel lblTamanho = new JLabel("Escolha o Tamanho:");
		lblTamanho.setFont(new Font("Bernard MT Condensed", Font.PLAIN, 19));
		lblTamanho.setBounds(10, 137, 184, 22);
		contentPane.add(lblTamanho);
		
		JRadioButton rdPequena = new JRadioButton("Pequena");
		rdPequena.setBounds(10, 166, 109, 23);
		contentPane.add(rdPequena);
		
		JRadioButton rdMedia = new JRadioButton("Média");
		rdMedia.setBounds(10, 192, 109, 23);
		contentPane.add(rdMedia);
		
		JRadioButton rdGrande = new JRadioButton("Grande");
		rdGrande.setBounds(10, 218, 109, 23);
		contentPane.add(rdGrande);
		
		JPanel panel = new JPanel();
		panel.setBounds(45, 11, 350, 90);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Faça seu pedido: ");
		lblTitulo.setBounds(131, 34, 157, 24);
		panel.add(lblTitulo);
		lblTitulo.setForeground(new Color(0, 0, 0));
		lblTitulo.setFont(new Font("Bernard MT Condensed", Font.BOLD, 21));
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(10, 0, 94, 90);
		panel.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-kawaii-french-fries-100.png"));
		
		JCheckBox chckBacon = new JCheckBox("Bacon");
		chckBacon.setBounds(286, 166, 97, 23);
		contentPane.add(chckBacon);
		
		JCheckBox chckCheddar = new JCheckBox("Cheddar");
		chckCheddar.setBounds(286, 192, 97, 23);
		contentPane.add(chckCheddar);
		
		JCheckBox chckMolho = new JCheckBox("Molho Verde");
		chckMolho.setBounds(286, 218, 97, 23);
		contentPane.add(chckMolho);
		
		JButton btnPedir = new JButton("Pedir");
		btnPedir.setBackground(new Color(255, 0, 0));
		btnPedir.setFont(new Font("Bernard MT Condensed", Font.PLAIN, 19));
		btnPedir.setForeground(new Color(255, 255, 255));
		btnPedir.setBounds(366, 321, 97, 30);
		contentPane.add(btnPedir);
		
		JLabel lblNewLabel_3 = new JLabel("Adicionais: ");
		lblNewLabel_3.setFont(new Font("Bernard MT Condensed", Font.PLAIN, 19));
		lblNewLabel_3.setBounds(287, 137, 137, 22);
		contentPane.add(lblNewLabel_3);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(10, 248, 246, 103);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("New label");
		lblNewLabel_2.setBounds(-14, 11, 90, 90);
		panel_1.add(lblNewLabel_2);
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-kawaii-soda-100.png"));
		
		JComboBox cmBoxBedida = new JComboBox();
		cmBoxBedida.setBounds(86, 45, 121, 22);
		panel_1.add(cmBoxBedida);
		cmBoxBedida.setModel(new DefaultComboBoxModel(new String[] {"", "Coca-Cola", "Fanta Uva", "Fanta Laranja", "Guaraná"}));
		
		JLabel lblNewLabel_1 = new JLabel("Escolha a Bebida:");
		lblNewLabel_1.setBounds(86, 11, 184, 24);
		panel_1.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("Bernard MT Condensed", Font.PLAIN, 19));

	}
}
