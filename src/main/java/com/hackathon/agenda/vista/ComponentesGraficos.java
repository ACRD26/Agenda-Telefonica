package com.hackathon.agenda.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Time;

public final class ComponentesGraficos {

    private static final Color COLOR_ERROR = Color.RED;
    public static final Color COLOR_EXITO = new Color(1,128,0);
    private  static final  int ESPACIO_FILAS = 5;

    private ComponentesGraficos(){}

    public  static JTextField crearCampoTexto(int columnas,String texto){
        JTextField campo = new JTextField(columnas);
        campo.putClientProperty("JTextField.placeholderText", texto);
        campo.putClientProperty("JTextField.showClearButton", true);
        return campo;
    }

    public static JPanel crearComponenteFila(String etiqueta, JComponent campo){
        JPanel bloque = new JPanel(new BorderLayout(0,5));
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Sanserif", Font.BOLD,12));
        lbl.putClientProperty("FlatLaf.style", "foreground: #a0a5b5;");
        bloque.add(lbl,BorderLayout.NORTH);
        bloque.add(campo,BorderLayout.CENTER);
        return  bloque;
    }

    public static JPanel creaFilaCampos(JPanel... bloques)
    {
        JPanel fila = new JPanel(new GridLayout(1,bloques.length,10,0));
        for(JPanel bloque: bloques){
            fila.add(bloque);
        }
        return  fila;

    }

    public static JPanel crearPanelEstado(JLabel etiqueta){
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(5,10,10,10));
        panel.add(etiqueta,BorderLayout.CENTER);
        return  panel;
    }

    public static JButton creatBoton(String texto){
        return  new JButton(texto);
    }

    public static JPanel crearPanelBotones (JButton... botones){
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        for (JButton boton : botones){
            panel.add(boton);
        }
        return  panel;
    }

    public static DefaultTableModel crearModeloTabla (String... columnas){
        return  new  DefaultTableModel(columnas,0){
            @Override
            public boolean isCellEditable(int fila, int columna){
                return  false;
            }
        };
    }

    public static JTable crearTabla (DefaultTableModel modelo){
        JTable tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);
        tabla.setRowHeight(32);
        tabla.setShowHorizontalLines(false);
        tabla.getTableHeader().setReorderingAllowed(false);
        return  tabla;
    }

    public static JLabel crearEtiquetaEstado(){
        return  new JLabel("");
    }

    public static void mostrarMensaje(JLabel etiqueta, String texto, Color color){
        etiqueta.setForeground(color);
        etiqueta.setText(texto);
        Timer t = new Timer(3000,e -> etiqueta.setText(""));
        t.start();
    }

    public static JButton creatBotonPrimario(String texto){
        JButton boton = new JButton(texto);
        boton.putClientProperty("FlatLaf.style",
                "background: #6c8cff; foreground: #ffffff; arc: 12");
        return boton;
    }

    public static JButton creatBotonPeligro(String texto){
        JButton boton = new JButton(texto);
        boton.putClientProperty("FlatLaf.style",
                "foreground: #ef5b5b; borderColor: #ef5b5b; arc: 12");
        return boton;
    }

    public static JLabel crearTituloSeccion(String texto) {
        JLabel titulo = new JLabel(texto);
        // Aplica estilo H2, negrita y color primario/acento
        titulo.putClientProperty("FlatLaf.styleClass", "h2");
        titulo.putClientProperty("FlatLaf.style", "font: bold +2; foreground: $Component.accentColor;");
        return titulo;
    }

    public static JPanel crearEncabezado(String titulo, String subtitulo) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 5, 15, 5));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.putClientProperty("FlatLaf.styleClass", "h1");
        lblTitulo.putClientProperty("FlatLaf.style", "font: bold +4; foreground: #ffffff;");

        JLabel lblSubtitulo = new JLabel(subtitulo);
        lblSubtitulo.putClientProperty("FlatLaf.style", "foreground: #8a8f9e; font: -1;");

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(lblSubtitulo, BorderLayout.SOUTH);
        return panel;
    }

    public static void mostrarEstadoCargaTabla(JTable tabla, boolean cargando) {
        if (cargando) {
            tabla.setEnabled(false);
            DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
            modelo.setRowCount(0); // Limpiar datos actuales
            modelo.addRow(new Object[]{"Cargando...", "Cargando...", "Cargando..."});
        } else {
            tabla.setEnabled(true);
        }
    }

}
