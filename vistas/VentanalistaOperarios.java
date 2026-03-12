package vistas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;

import data.ModeloDatos;
import logica.Operario;

public class VentanalistaOperarios extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VentanalistaOperarios(ModeloDatos modelo) {

        setTitle("Lista de Operarios");
        setSize(500,300);
        setLocationRelativeTo(null);

        String columnas[] = {"Documento","Nombre","Sueldo","Antiguedad","Aumento","Sueldo Nuevo"};

        modeloTabla = new DefaultTableModel(null, columnas);
        tabla = new JTable(modeloTabla);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarDatos(modelo);
    }

    private void cargarDatos(ModeloDatos modelo) {

        HashMap<String, Operario> mapa = modelo.getMapaOperarios();

        for (Operario op : mapa.values()) {

            Object fila[] = {
                    op.getDocumento(),
                    op.getNombre(),
                    op.getSueldo(),
                    op.getAntiguedad(),
                    op.getAumento(),
                    op.getSueldoNuevo()
            };

            modeloTabla.addRow(fila);
        }
    }
}