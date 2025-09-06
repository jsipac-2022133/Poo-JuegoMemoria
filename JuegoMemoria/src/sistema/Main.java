package sistema;

import controlador.ControladorJuego;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author James
 */
/*
Autor: James Sipac
Fecha de creación: 05/09/2025
Fecha de última modificación: 05/09/2025

Descripción:
Implementación del clásico juego de memoria en Java utilizando el patrón MVC 
(Modelo-Vista-Controlador) y la biblioteca Swing. 
El sistema permite que dos jugadores compitan por turnos destapando fichas 
representadas con emojis en un tablero de tamaño variable definido al inicio 
de la partida. 

Fuentes de información y referencias:
- Documentación oficial de Java (Swing y colecciones).
- Material de clases de Programación Orientada a Objetos.
- Ejemplos y prácticas del patrón MVC en interfaces gráficas.
*/



import javax.swing.*;
import modelo.ModeloJuego;
import vista.VistaJuego;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int tamaño = pedirTamañoInicial();
            if (tamaño <= 0) return; // usuario canceló
            ModeloJuego modelo = new ModeloJuego(tamaño);
            ControladorJuego controlador = new ControladorJuego(modelo);
            VistaJuego vista = new VistaJuego(controlador, modelo);
            controlador.setVista(vista);
            vista.setVisible(true);
        });
    }

    private static int pedirTamañoInicial() {
        int tamaño = -1;
        boolean valido = false;
        do {
            String entrada = JOptionPane.showInputDialog(
                    null,
                    "¿De qué dimensiones quiere que sea el tablero?\nIntroduzca un número par (ej.: 4 para 4x4):",
                    "Dimensiones del tablero",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (entrada == null) {
                return -1;
            }
            entrada = entrada.trim();
            try {
                int n = Integer.parseInt(entrada);
                if (n < 2) {
                    JOptionPane.showMessageDialog(null, "El número debe ser al menos 2.", "Error", JOptionPane.ERROR_MESSAGE);
                } else if (n % 2 != 0) {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un número par para que haya parejas (ej.: 4, 6, 8).", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    tamaño = n;
                    valido = true;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } while (!valido);
        return tamaño;
    }
}

