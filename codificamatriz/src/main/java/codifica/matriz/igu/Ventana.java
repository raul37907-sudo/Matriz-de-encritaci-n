package codifica.matriz.igu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class Ventana extends JPanel {
	private JFrame jfmVentana;
	private JLabel jLbMensaje;
	private JLabel jLbMensajeCifrado;
	private TextField txtMensaje;
	private TextArea txtMensajeDesCifrado;
	private String[][] matriz = new String[7][7];

	public void ventana() {
		jfmVentana = new JFrame("Index");
		jfmVentana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jfmVentana.setSize(450, 500);
		jfmVentana.setLayout(new BorderLayout());
		jfmVentana.setLocationRelativeTo(null);
		jfmVentana.setResizable(false);
		jfmVentana.add(componentes());
		jfmVentana.setVisible(true);

	} // de la ventana

	private Component componentes() {

		jLbMensaje = new JLabel("Ingresa tu texto solo letras y numeros");
		jLbMensaje.setFont(new Font("Arial Black", Font.PLAIN, 15));
		jLbMensaje.setForeground(Color.BLACK);
		jLbMensaje.setSize(15, 30);

		jLbMensajeCifrado = new JLabel("Tu Mensaje  Cifrado  Es ");
		jLbMensajeCifrado.setFont(new Font("Arial Black", Font.PLAIN, 15));
		jLbMensajeCifrado.setForeground(Color.BLACK);

		txtMensaje = new TextField(8);
		txtMensaje.setBackground(Color.gray);
		txtMensaje.setForeground(Color.WHITE);
		txtMensaje.setFont(new Font("Arial Black", Font.PLAIN, 18));

		txtMensajeDesCifrado = new TextArea(5,10);
		txtMensajeDesCifrado.setBackground(Color.gray);
		txtMensajeDesCifrado.setForeground(Color.WHITE);
		txtMensajeDesCifrado.setFont(new Font("Arial Black", Font.PLAIN, 18));

		
		validarNumYLetras(txtMensaje, jLbMensajeCifrado);

		// JPanel panelContenedor = new JPanel ( new FlowLayout(FlowLayout.CENTER)); //
		// los componentes los centra de forma horizontal
		JPanel panelContenedor = new JPanel();
		panelContenedor.setLayout(new BoxLayout(panelContenedor, BoxLayout.Y_AXIS));// los organiza por filas bien
																					// centrados
		JPanel panelSuperior = new JPanel();
		panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));

		JPanel panelCentral = new JPanel(); // (LayoutManager) new FlowLayout(FlowLayout.CENTER));
		panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));

		JPanel panelInferior = new JPanel();
		panelInferior.setLayout(new BoxLayout(panelInferior, BoxLayout.PAGE_AXIS));

		panelSuperior.add(jLbMensaje);
		panelSuperior.add(Box.createVerticalStrut(20)); // Espacio
		panelSuperior.add(txtMensaje);
		panelSuperior.add(Box.createVerticalStrut(50)); // Espacio

	

		panelInferior.add(Box.createVerticalStrut(50));
		panelInferior.add(jLbMensajeCifrado);
		panelInferior.add(Box.createVerticalStrut(20));

		panelInferior.add(txtMensajeDesCifrado);

		panelContenedor.add(Box.createVerticalStrut(20));
		panelContenedor.add(panelSuperior);
		panelContenedor.add(panelCentral);
		panelContenedor.add(panelInferior);

		this.add(panelContenedor);
		matriz();
		return this;
	}

	

	public void  matriz() {
		
		// PRIMER FILAString
		matriz[0][0] = "*";

		for (int j = 1; j < 7; j++) {
			matriz[0][j] = String.valueOf((char) ('A' + j - 1));
		}

		// primera columna
		for (int i = 1; i < 7; i++) {
			matriz[i][0] = String.valueOf((char) ('A' + i - 1));
		}

	
		// Contenido: letras a-z + números 0-9
		int ascii = 'a';
		int num = 0;

		for (int i = 1; i < 7; i++) {
			for (int j = 1; j < 7; j++) {
				if (num < 26) {
					matriz[i][j] = String.valueOf((char) ascii);
					ascii++;
				} else {
					matriz[i][j] = String.valueOf(num - 26); // números del 0 al 9
				}
				num++;
			}
		}

		imprimir(matriz);
	}

	@SuppressWarnings("unlikely-arg-type")
	public String buscarPosicion(char c, String[][] matriz) {
	    for (int i = 0; i < matriz.length; i++) {
	        for (int j = 0; j < matriz[i].length; j++) {
	            if (matriz[i][j].equals(String.valueOf(c))) {
	                return "(" + (char)('A' + i-1) + "," + (char)('A' + j-1) + ")";
	            }
	        }
	    }
	    return "(?,?)"; // si no se encuentra
	}

	public void imprimir(String[][] matriz) {
//			imprimir matriz
		for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				System.out.print((matriz[i][j]) == null ? " - " : matriz[i][j] + "  ");
			}
			System.out.print("\n \n");
		}

	}
	public void validarNumYLetras(TextField txt, JLabel jLbMensajeCifrado2) {
		List <String> list = new ArrayList<>();
		txt.addKeyListener(new KeyAdapter() {

			 @Override
		        public void keyPressed(KeyEvent e) {
		            // Detectar tecla de borrar
		            if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
		                if (!list.isEmpty()) {
		                    list.remove(list.size() - 1); // elimina el último elemento
		                }
		                txtMensajeDesCifrado.setText(list.toString());
		                return; // salir para no procesar como letra
		            }
		        }
			
			@Override
			public void keyTyped(KeyEvent e) {

				char c = e.getKeyChar();
				if (!Character.isLetterOrDigit(c) && !Character.isSpaceChar(c)) { // permite letras numeros y espacios
					e.consume(); // evita escribir el caracter invalido
					jLbMensajeCifrado2.setText("CARACTER INGRESADO INCORRECTO");
					jLbMensajeCifrado2.setForeground(Color.red);
				} else { // permite letras numeros y espacios
					jLbMensajeCifrado2.setText("Tu Mensaje  Cifrado  Es");
					jLbMensajeCifrado2.setForeground(Color.BLACK);
					String  men= buscarPosicion(c,matriz);
					
					list .add(men);
					
				}
				txtMensajeDesCifrado.setText(list.toString());
				System.out.println(c + "-> "+ txtMensajeDesCifrado.getText().toString());
			}
		});
	}
	

} // de la clase
