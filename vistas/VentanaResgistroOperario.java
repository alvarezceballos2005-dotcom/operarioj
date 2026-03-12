package vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import logica.*;
import data.*;

public class VentanaResgistroOperario extends JFrame implements ActionListener {

    private JTextField txtDocumento, txtNombre, txtSueldo, txtAntiguedad;
    private JLabel lblResultado;
    private JButton btnRegistrar, btnConsultar, btnLimpiar, btnVer;

    private Procesos procesos = new Procesos();
    private ModeloDatos modelo = new ModeloDatos();

    public VentanaResgistroOperario() {

        setTitle("Registro Operario");
        setSize(400,400);
        setLayout(new GridLayout(8,2));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Documento"));
        txtDocumento = new JTextField();
        add(txtDocumento);

        add(new JLabel("Nombre"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Sueldo"));
        txtSueldo = new JTextField();
        add(txtSueldo);

        add(new JLabel("Antigüedad"));
        txtAntiguedad = new JTextField();
        add(txtAntiguedad);

        btnRegistrar = new JButton("Registrar");
        btnConsultar = new JButton("Consultar");
        btnLimpiar = new JButton("Limpiar");
        btnVer = new JButton("Ver Registros");
        add(btnVer);

        add(btnRegistrar);
        add(btnConsultar);
        add(btnLimpiar);

        lblResultado = new JLabel("");
        add(lblResultado);

        btnRegistrar.addActionListener(this);
        btnConsultar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnVer.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnRegistrar) {
            registrar();
        }

        if (e.getSource() == btnConsultar) {
            consultar();
        }

        if (e.getSource() == btnLimpiar) {
            limpiar();
        }

        if (e.getSource() == btnVer) {
            verRegistros();
        }
    }

    private void registrar() {

        try {

            String doc = txtDocumento.getText();
            String nom = txtNombre.getText();
            double sueldo = Double.parseDouble(txtSueldo.getText());
            int antig = Integer.parseInt(txtAntiguedad.getText());

            Operario op = new Operario(doc, nom, sueldo, antig);

            procesos.calcularSueldoNuevo(op);

            String r = modelo.registrar(op);

            if (r.equals("ok")) {
                lblResultado.setText("Sueldo nuevo: " + op.getSueldoNuevo() +
                        " | Aumento: " + op.getAumento() + "%");
            } else {
                lblResultado.setText(r);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese datos numéricos correctos");
        }
    }

    private void consultar() {

        String doc = txtDocumento.getText();

        Operario op = modelo.consultar(doc);

        if (op != null) {

            txtNombre.setText(op.getNombre());
            txtSueldo.setText(op.getSueldo() + "");
            txtAntiguedad.setText(op.getAntiguedad() + "");

            lblResultado.setText("Sueldo nuevo: " + op.getSueldoNuevo());

        } else {
            lblResultado.setText("No existe el operario");
        }
    }

    private void limpiar() {
        txtDocumento.setText("");
        txtNombre.setText("");
        txtSueldo.setText("");
        txtAntiguedad.setText("");
        lblResultado.setText("");
    }
    
    private void verRegistros() {

        VentanalistaOperarios v = new VentanalistaOperarios(modelo);
        v.setVisible(true);

    }
}