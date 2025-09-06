/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author James
 */
import javax.swing.*;
import modelo.Carta;
import modelo.Jugador;
import modelo.ModeloJuego;
import vista.VistaJuego;

public class ControladorJuego {

    private ModeloJuego modelo;
    private VistaJuego vista;
    private Carta cartaSeleccionada = null;
    private boolean bloqueado = false;

    public ControladorJuego(ModeloJuego modelo) {
        this.modelo = modelo;
    }

    public void setVista(VistaJuego vista) {
        this.vista = vista;
        this.vista.actualizar();
    }

    public void seleccionarCarta(int fila, int columna) {
        if (bloqueado) {
            return;
        }

        Carta carta = modelo.getTablero().getCarta(fila, columna);
        if (carta.isEmparejada() || carta.isRevelada()) {
            return;
        }
        if (carta == cartaSeleccionada) {
            return;
        }

        // Revelar inmediatamente y actualizar vista
        carta.setRevelada(true);
        vista.actualizar();

        if (cartaSeleccionada == null) {
            cartaSeleccionada = carta;
            return;
        }

        // segunda carta: comparar
        if (carta.getSimbolo().equals(cartaSeleccionada.getSimbolo())) {
            carta.setEmparejada(true);
            cartaSeleccionada.setEmparejada(true);
            modelo.getJugadorActual().aumentarPuntos();
            cartaSeleccionada = null;
            vista.actualizar();

            if (modelo.getTablero().estaCompleto()) {
                mostrarResultadoFinal();
            }
        } else {
            // no coinciden: esperar un instante, ocultar, cambiar turno
            bloqueado = true;
            Timer t = new Timer(800, ev -> {
                carta.setRevelada(false);
                cartaSeleccionada.setRevelada(false);
                cartaSeleccionada = null;
                modelo.cambiarTurno();
                vista.actualizar();
                bloqueado = false;
            });
            t.setRepeats(false);
            t.start();
        }
    }

    public void reiniciar() {
        int n = modelo.getTablero().getTamaño();
        modelo = new ModeloJuego(n);
        vista.setModelo(modelo);
        vista.reconstruirTablero();
    }

    public void cambiarTamaño() {
        int nuevo = pedirTamaño();
        if (nuevo <= 0) {
            return; 
        }
        modelo = new ModeloJuego(nuevo);
        vista.setModelo(modelo);
        vista.reconstruirTablero();
    }

    private int pedirTamaño() {
        int tamaño = -1;
        boolean valido = false;
        do {
            String entrada = JOptionPane.showInputDialog(vista,
                    "Ingrese el tamaño del tablero (número par, ej.: 4 para 4x4):",
                    "Nuevo tamaño",
                    JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return -1;
            }
            entrada = entrada.trim();
            try {
                int n = Integer.parseInt(entrada);
                if (n < 2) {
                    JOptionPane.showMessageDialog(vista, "El número debe ser al menos 2.", "Error", JOptionPane.ERROR_MESSAGE);
                } else if (n % 2 != 0) {
                    JOptionPane.showMessageDialog(vista, "Debe ingresar un número par para que haya parejas.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    tamaño = n;
                    valido = true;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, "Por favor ingrese un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } while (!valido);
        return tamaño;
    }

    private void mostrarResultadoFinal() {
        Jugador j1 = modelo.getJugador1();
        Jugador j2 = modelo.getJugador2();
        String ganador;
        if (j1.getPuntos() > j2.getPuntos()) {
            ganador = j1.getNombre();
        } else if (j2.getPuntos() > j1.getPuntos()) {
            ganador = j2.getNombre();
        } else {
            ganador = "Empate";
        }

        String msg = String.format("Partida finalizada.\n%s: %d pares\n%s: %d pares\nGanador: %s",
                j1.getNombre(), j1.getPuntos(), j2.getNombre(), j2.getPuntos(), ganador);

        int opt = JOptionPane.showConfirmDialog(vista, msg + "\n\n¿Jugar otra partida?", "Resultado", JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            int nuevo = pedirTamaño();
            if (nuevo > 0) {
                modelo = new ModeloJuego(nuevo);
                vista.setModelo(modelo);
                vista.reconstruirTablero();
            } else {
                reiniciar();
            }
        } else {
            vista.dispose();
        }
    }
}
