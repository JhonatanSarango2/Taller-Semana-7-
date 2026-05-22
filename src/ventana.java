import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ventana extends JFrame {
    private JTabbedPane tabbedPane1;
    private JTabbedPane Busquedasyordenamiento;
    private JPanel panel1;
    private JPanel registro;
    private JPanel busquedas;
    private JPanel recursividad;
    private JPanel Busquedas;
    private JPanel Recursividad;
    private JComboBox<String> comboBox1;
    private JComboBox<String> comboBox2;
    private JTextArea textArea1;
    private JTextPane textPane3;
    private JTextPane textPane4;
    private JTextArea textArea2;
    private JTextArea textArea3;
    private JTextArea textArea6;
    private JButton buscarCaballeroMasPoderosoButton;
    private JButton contarCaballerosButton;
    private JButton sumarRecompensaButton;
    private JButton generarInformeButton;
    private JButton buscarPorNombreButton;
    private JButton buscarPorCodigoButton;
    private JButton ordenarPorPoderDescendenteButton;
    private JSpinner spinner1;
    private JSpinner spinner2;
    private JSpinner spinner3;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JButton agregarCaballeroButton;
    private JButton modificarCaballeroButton;
    private JButton borrarCaballeroButton;

    private GestionCaballeros gestion;

    public ventana() {
        gestion = new GestionCaballeros();
        crearComponentes();
        configurarVentana();
        inicializarCombos();
        inicializarSpinners();
        actualizarListaCaballerosRegistrados();

        agregarCaballeroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int codigo = (Integer) spinner1.getValue();
                    String nombre = textField1.getText().trim();
                    String rango = comboBox1.getSelectedItem().toString();
                    String constelacion = textField2.getText().trim();
                    int nivelPoder = (Integer) spinner2.getValue();
                    String mision = textField3.getText().trim();
                    int dificultad = (Integer) spinner3.getValue();
                    double recompensa = Double.parseDouble(textField4.getText().trim());

                    if (nombre.isEmpty() || constelacion.isEmpty() || mision.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete todos los campos de texto.");
                        return;
                    }

                    Caballero nuevo = new Caballero(codigo, nombre, rango, constelacion,
                            nivelPoder, mision, dificultad, recompensa);

                    if (gestion.agregarCaballero(nuevo)) {
                        JOptionPane.showMessageDialog(null, "Caballero registrado con éxito.");
                        actualizarListaCaballerosRegistrados();
                        limpiarCampos();
                    } else {
                        JOptionPane.showMessageDialog(null, "Ya existe un caballero con ese código.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese una recompensa válida.");
                }
            }
        });

        modificarCaballeroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int codigo = (Integer) spinner1.getValue();
                    String nombre = textField1.getText().trim();
                    String rango = comboBox1.getSelectedItem().toString();
                    String constelacion = textField2.getText().trim();
                    int nivelPoder = (Integer) spinner2.getValue();
                    String mision = textField3.getText().trim();
                    int dificultad = (Integer) spinner3.getValue();
                    double recompensa = Double.parseDouble(textField4.getText().trim());

                    if (gestion.modificarCaballero(codigo, nombre, rango, constelacion,
                            nivelPoder, mision, dificultad, recompensa)) {
                        JOptionPane.showMessageDialog(null, "Caballero modificado con éxito.");
                        actualizarListaCaballerosRegistrados();
                    } else {
                        JOptionPane.showMessageDialog(null, "No existe un caballero con ese código.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese una recompensa válida.");
                }
            }
        });

        buscarPorNombreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = textPane3.getText().trim();
                Caballero c = gestion.buscarPorNombreSecuencial(nombre);
                if (c != null) {
                    textArea2.setText("Encontrado:\n" + c.toString());
                } else {
                    textArea2.setText("No se encontró el caballero.");
                }
            }
        });

        buscarPorCodigoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int codigo = Integer.parseInt(textPane4.getText().trim());
                    Caballero c = gestion.buscarPorCodigoBinario(codigo);
                    if (c != null) {
                        textArea2.setText("Encontrado:\n" + c.toString());
                    } else {
                        textArea2.setText("No se encontró el caballero.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese un código válido.");
                }
            }
        });

        borrarCaballeroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigoTexto = textPane4.getText().trim();
                String nombreTexto = textPane3.getText().trim();

                if (!codigoTexto.isEmpty()) {
                    try {
                        int codigo = Integer.parseInt(codigoTexto);
                        if (gestion.borrarPorCodigo(codigo)) {
                            JOptionPane.showMessageDialog(null, "Caballero eliminado con éxito.");
                            actualizarListaCaballerosRegistrados();
                            textArea2.setText("Se eliminó el caballero con código: " + codigo);
                            textPane4.setText("");
                        } else {
                            JOptionPane.showMessageDialog(null, "No existe un caballero con ese código.");
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Ingrese un código válido para borrar.");
                    }
                } else if (!nombreTexto.isEmpty()) {
                    if (gestion.borrarPorNombre(nombreTexto)) {
                        JOptionPane.showMessageDialog(null, "Caballero eliminado con éxito.");
                        actualizarListaCaballerosRegistrados();
                        textArea2.setText("Se eliminó el caballero con nombre: " + nombreTexto);
                        textPane3.setText("");
                    } else {
                        JOptionPane.showMessageDialog(null, "No existe un caballero con ese nombre.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Ingrese el código o el nombre del caballero que desea borrar.");
                }
            }
        });

        ordenarPorPoderDescendenteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ArrayList<Caballero> ordenados = gestion.ordenarPorPoderDescendente();
                String texto = "CABALLEROS ORDENADOS POR PODER\n";
                for (Caballero c : ordenados) {
                    texto = texto + c.toString() + "\n";
                }
                textArea2.setText(texto);
            }
        });

        buscarCaballeroMasPoderosoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Caballero c = gestion.buscarMasPoderosoRecursivo(0);
                textArea3.setText("Caballero más poderoso:\n" + c.toString());
            }
        });

        contarCaballerosButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String rango = comboBox2.getSelectedItem().toString();
                int total = gestion.contarPorRangoRecursivo(rango, 0);
                textArea6.setText("Cantidad de caballeros de rango " + rango + ": " + total);
            }
        });

        sumarRecompensaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String rango = comboBox2.getSelectedItem().toString();
                double suma = gestion.sumaRecompensasPorRangoRecursiva(rango, 0);
                textArea6.setText("Suma de recompensas del rango " + rango + ": " + suma);
            }
        });

        generarInformeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String texto = "INFORME DEL SANTUARIO\n";
                for (Caballero c : gestion.getListaCaballeros()) {
                    texto = texto + gestion.generarInforme(c);
                }
                textArea6.setText(texto);
            }
        });
    }

    private void crearComponentes() {
        panel1 = new JPanel(new BorderLayout());
        tabbedPane1 = new JTabbedPane();
        registro = new JPanel(new BorderLayout());
        busquedas = new JPanel(new BorderLayout());
        recursividad = new JPanel(new BorderLayout());

        comboBox1 = new JComboBox<String>();
        comboBox2 = new JComboBox<String>();
        spinner1 = new JSpinner();
        spinner2 = new JSpinner();
        spinner3 = new JSpinner();
        textField1 = new JTextField();
        textField2 = new JTextField();
        textField3 = new JTextField();
        textField4 = new JTextField();
        textPane3 = new JTextPane();
        textPane4 = new JTextPane();
        textArea1 = new JTextArea();
        textArea2 = new JTextArea();
        textArea3 = new JTextArea();
        textArea6 = new JTextArea();
        agregarCaballeroButton = new JButton("Agregar caballero");
        modificarCaballeroButton = new JButton("Modificar por código");
        borrarCaballeroButton = new JButton("Borrar por código o nombre");
        buscarPorNombreButton = new JButton("Buscar por nombre");
        buscarPorCodigoButton = new JButton("Buscar por código");
        ordenarPorPoderDescendenteButton = new JButton("Ordenar por poder descendente");
        buscarCaballeroMasPoderosoButton = new JButton("Buscar caballero más poderoso");
        contarCaballerosButton = new JButton("Contar caballeros");
        sumarRecompensaButton = new JButton("Sumar recompensa");
        generarInformeButton = new JButton("Generar informe");

        JPanel formulario = new JPanel(new GridLayout(5, 4, 5, 5));
        formulario.add(new JLabel("Código:"));
        formulario.add(spinner1);
        formulario.add(new JLabel("Nombre:"));
        formulario.add(textField1);
        formulario.add(new JLabel("Rango:"));
        formulario.add(comboBox1);
        formulario.add(new JLabel("Constelación:"));
        formulario.add(textField2);
        formulario.add(new JLabel("Nivel poder:"));
        formulario.add(spinner2);
        formulario.add(new JLabel("Misión:"));
        formulario.add(textField3);
        formulario.add(new JLabel("Dificultad:"));
        formulario.add(spinner3);
        formulario.add(new JLabel("Recompensa:"));
        formulario.add(textField4);
        formulario.add(agregarCaballeroButton);
        formulario.add(modificarCaballeroButton);
        registro.add(formulario, BorderLayout.NORTH);
        registro.add(new JScrollPane(textArea1), BorderLayout.CENTER);

        JPanel panelBusqueda = new JPanel(new GridLayout(4, 3, 5, 5));
        panelBusqueda.add(new JLabel("Nombre:"));
        panelBusqueda.add(textPane3);
        panelBusqueda.add(buscarPorNombreButton);
        panelBusqueda.add(new JLabel("Código:"));
        panelBusqueda.add(textPane4);
        panelBusqueda.add(buscarPorCodigoButton);
        panelBusqueda.add(new JLabel("Borrar:"));
        panelBusqueda.add(new JLabel("Usa nombre o código"));
        panelBusqueda.add(borrarCaballeroButton);
        panelBusqueda.add(new JLabel("Ordenar:"));
        panelBusqueda.add(ordenarPorPoderDescendenteButton);
        busquedas.add(panelBusqueda, BorderLayout.NORTH);
        busquedas.add(new JScrollPane(textArea2), BorderLayout.CENTER);

        JPanel panelRec = new JPanel(new GridLayout(3, 3, 5, 5));
        panelRec.add(buscarCaballeroMasPoderosoButton);
        panelRec.add(new JLabel("Rango:"));
        panelRec.add(comboBox2);
        panelRec.add(contarCaballerosButton);
        panelRec.add(sumarRecompensaButton);
        panelRec.add(generarInformeButton);
        recursividad.add(panelRec, BorderLayout.NORTH);
        recursividad.add(new JScrollPane(textArea3), BorderLayout.CENTER);
        recursividad.add(new JScrollPane(textArea6), BorderLayout.SOUTH);

        tabbedPane1.addTab("Registro", registro);
        tabbedPane1.addTab("Búsquedas", busquedas);
        tabbedPane1.addTab("Recursividad e informe", recursividad);
        panel1.add(tabbedPane1, BorderLayout.CENTER);
    }

    private void configurarVentana() {
        setContentPane(panel1);
        setTitle("Misiones de Caballeros del Zodiaco");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void inicializarCombos() {
        comboBox1.addItem("Bronce");
        comboBox1.addItem("Plata");
        comboBox1.addItem("Oro");
        comboBox2.addItem("Bronce");
        comboBox2.addItem("Plata");
        comboBox2.addItem("Oro");
    }

    private void inicializarSpinners() {
        spinner1.setModel(new SpinnerNumberModel(106, 1, 9999, 1));
        spinner2.setModel(new SpinnerNumberModel(5, 1, 10, 1));
        spinner3.setModel(new SpinnerNumberModel(1, 1, 5, 1));
    }

    private void actualizarListaCaballerosRegistrados() {
        String texto = "CABALLEROS REGISTRADOS\n";
        for (Caballero c : gestion.getListaCaballeros()) {
            texto = texto + c.toString() + "\n";
        }
        textArea1.setText(texto);
    }

    private void limpiarCampos() {
        textField1.setText("");
        textField2.setText("");
        textField3.setText("");
        textField4.setText("");
    }

    public static void main(String[] args) {
        new ventana();
    }
}
