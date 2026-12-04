/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package procesardatos;
/**
 *
 * @author mikim
 */
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

  public class InterfazParticipante extends JFrame {

    // Instancia de la clase de procesamiento
    private final ProcesarDatos procesador = new ProcesarDatos();

    // Componentes de la interfaz
    private JTextField txtMatricula;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtCuatrimestre;
    private JButton btnCapturar;
    private JButton btnPresentar;

    public InterfazParticipante() {
        initComponentes();
    }

    private void initComponentes() {
        setTitle("Registro de Participante");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        txtMatricula = new JTextField();
        txtNombres = new JTextField();
        txtApellidos = new JTextField();
        txtCuatrimestre = new JTextField();
        btnCapturar = new JButton("Capturar");
        btnPresentar = new JButton("Presentar");

        panel.add(new JLabel("Matrícula:"));
        panel.add(txtMatricula);
        panel.add(new JLabel("Nombres:"));
        panel.add(txtNombres);
        panel.add(new JLabel("Apellidos:"));
        panel.add(txtApellidos);
        panel.add(new JLabel("Cuatrimestre:"));
        panel.add(txtCuatrimestre);
        panel.add(btnCapturar);
        panel.add(btnPresentar);

        // Eventos de los botones
        btnCapturar.addActionListener(e -> capturar());
        btnPresentar.addActionListener(e -> presentar());

        add(panel);
        pack();
        setSize(420, 340);
        setLocationRelativeTo(null); // centrar ventana
    }

    /** Botón "Capturar": envía los datos a ProcesarDatos. */
    private void capturar() {
        String matricula = txtMatricula.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String cuatrimestre = txtCuatrimestre.getText().trim();

        if (matricula.isEmpty() || nombres.isEmpty()
                || apellidos.isEmpty() || cuatrimestre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor complete todos los campos.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        procesador.capturarDatos(matricula, nombres, apellidos, cuatrimestre);
        JOptionPane.showMessageDialog(this,
                "Datos capturados correctamente.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Botón "Presentar": muestra los datos almacenados. */
    private void presentar() {
        if (!procesador.hayDatos()) {
            JOptionPane.showMessageDialog(this,
                    "Primero debe capturar los datos.",
                    "Sin datos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this,
                procesador.presentarDatos(),
                "Datos del Participante", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new InterfazParticipante().setVisible(true));
    }
}

