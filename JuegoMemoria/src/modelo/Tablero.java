/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author James
 */
import java.util.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tablero {

    private final int tamaño; 
    private final ArrayList<Carta> cartas;
    
    private static final List<String> EMOJIS = List.of(
            "🍎", "🐶", "🚗", "🎵", "🌟", "🍕", "⚽", "🐱", "🌈", "🍩", "🐼", "🎈",
            "🍀", "🚀", "🎲", "🦊", "🐸", "🍓", "🐵", "🦁", "🐯", "🐷", "🐮", "🐔",
            "🌙", "⭐", "🔥", "💧", "🍇", "🍉", "🍌", "🍒", "⚡", "❄️", "🍿", "🎁",
            "🎮", "📚", "✈️", "🏆", "🎤", "🔔", "🔑", "🏀", "🏈", "🎹", "📷", "⌛", "🔒", "🔭"
    );

    public Tablero(int tamaño) {
        if (tamaño < 2) {
            throw new IllegalArgumentException("El tamaño debe ser al menos 2.");
        }
        if (tamaño % 2 != 0) {
            throw new IllegalArgumentException("El tamaño debe ser par para que existan parejas.");
        }
        this.tamaño = tamaño;
        this.cartas = new ArrayList<>();
        inicializarCartas();
    }

    private void inicializarCartas() {
        cartas.clear();
        int pares = (tamaño * tamaño) / 2;
        if (EMOJIS.size() < pares) {
            throw new IllegalArgumentException("No hay suficientes símbolos para el tablero pedido.");
        }
        List<String> uso = new ArrayList<>(EMOJIS.subList(0, pares));
        // duplicar cada símbolo
        for (String s : uso) {
            cartas.add(new Carta(s));
            cartas.add(new Carta(s));
        }
        Collections.shuffle(cartas);
    }

    public Carta getCarta(int fila, int columna) {
        int idx = fila * tamaño + columna;
        return cartas.get(idx);
    }

    public int getTamaño() {
        return tamaño;
    }

    public void reset() {
        for (Carta c : cartas) {
            c.setRevelada(false);
            c.setEmparejada(false);
        }
        Collections.shuffle(cartas);
    }

    public boolean estaCompleto() {
        for (Carta c : cartas) {
            if (!c.isEmparejada()) {
                return false;
            }
        }
        return true;
    }
}
