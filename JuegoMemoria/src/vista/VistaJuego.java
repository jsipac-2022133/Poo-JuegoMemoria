/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author James
 */
import controlador.ControladorJuego;
import javax.swing.*;
import java.awt.*;
import modelo.Carta;
import modelo.ModeloJuego;

public class VistaJuego extends JFrame {

    private ControladorJuego controlador;
    private ModeloJuego modelo;

    private JPanel panelTablero;
    private BotonCarta[][] botones;
    private JLabel etiquetaPuntuacion;
    private JButton botonReiniciar;
    private JButton botonCambiarTamaño;

    public VistaJuego(ControladorJuego controlador, ModeloJuego modelo) {
        this.controlador = controlador;
        this.modelo = modelo;

        setTitle("Juego de Memoria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Top: controles
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botonReiniciar = new JButton("Reiniciar");
        botonReiniciar.addActionListener(e -> controlador.reiniciar());
        botonCambiarTamaño = new JButton("Cambiar tamaño");
        botonCambiarTamaño.addActionListener(e -> controlador.cambiarTamaño());
        top.add(botonReiniciar);
        top.add(botonCambiarTamaño);
        add(top, BorderLayout.NORTH);

        panelTablero = new JPanel();
        add(panelTablero, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        etiquetaPuntuacion = new JLabel();
        bottom.add(etiquetaPuntuacion);
        add(bottom, BorderLayout.SOUTH);

        construirTablero();
        actualizar();

        pack();
        setLocationRelativeTo(null);
    }

    private void construirTablero() {
        int n = modelo.getTablero().getTamaño();
        panelTablero.removeAll();
        panelTablero.setLayout(new GridLayout(n, n, 6, 6));
        botones = new BotonCarta[n][n];
        int pref = Math.max(400, n * 70);
        panelTablero.setPreferredSize(new Dimension(pref, pref));

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                BotonCarta btn = new BotonCarta(i, j);
                botones[i][j] = btn;
                panelTablero.add(btn);
            }
        }
    }

    public void reconstruirTablero() {
        construirTablero();
        actualizar();
        pack();
    }

    public void setModelo(ModeloJuego nuevoModelo) {
        this.modelo = nuevoModelo;
    }

    public void actualizar() {
        int n = modelo.getTablero().getTamaño();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                botones[i][j].actualizar();
            }
        }
        String texto = String.format("%s: %d  |  %s: %d  |  Turno: %s",
                modelo.getJugador1().getNombre(), modelo.getJugador1().getPuntos(),
                modelo.getJugador2().getNombre(), modelo.getJugador2().getPuntos(),
                modelo.getJugadorActual().getNombre());
        etiquetaPuntuacion.setText(texto);
    }

    private class BotonCarta extends JButton {

        private final int fila;
        private final int columna;

        public BotonCarta(int fila, int columna) {
            this.fila = fila;
            this.columna = columna;
            setFont(getFont().deriveFont(28f));
            actualizar();
            addActionListener(e -> controlador.seleccionarCarta(fila, columna));
        }

        public void actualizar() {
            Carta carta = modelo.getTablero().getCarta(fila, columna);
            if (carta.isEmparejada() || carta.isRevelada()) {
                setText(carta.getSimbolo());
                setEnabled(!carta.isEmparejada());
            } else {
                setText("❓");
                setEnabled(true);
            }
        }
    }
}
