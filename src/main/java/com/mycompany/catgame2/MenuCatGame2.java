/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catgame2;

import javax.swing.*;
import java.awt.*;

public class MenuCatGame2 extends JFrame {
    
    public MenuCatGame2() {
        setTitle("₍^. .^₎⟆ CAT GAME 2 ₍^. .^₎⟆");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Panel principal con fondo
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBackground(new Color(240, 248, 255)); // Alice Blue
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        
        // Título del juego
        JLabel titulo = new JLabel("CAT GAME 2");
        titulo.setFont(new Font("Arial", Font.BOLD, 36));
        titulo.setForeground(new Color(70, 130, 180));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Subtítulo con emoji de gato
        JLabel subtitulo = new JLabel("₍^. .^₎⟆ Tic Tac Toe ₍^. .^₎⟆");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 20));
        subtitulo.setForeground(new Color(100, 149, 237));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Espacio vertical
        panelPrincipal.add(titulo);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 10)));
        panelPrincipal.add(subtitulo);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 40)));
        
        // Botón Iniciar
        JButton btnIniciar = new JButton("INICIAR JUEGO");
        btnIniciar.setFont(new Font("Arial", Font.BOLD, 18));
        btnIniciar.setBackground(new Color(70, 130, 180));
        btnIniciar.setForeground(Color.WHITE);
        btnIniciar.setFocusPainted(false);
        btnIniciar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnIniciar.setMaximumSize(new Dimension(280, 55));
        btnIniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIniciar.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        // Hover effect para Iniciar
        btnIniciar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnIniciar.setBackground(new Color(100, 149, 237));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnIniciar.setBackground(new Color(70, 130, 180));
            }
        });
        
        btnIniciar.addActionListener(e -> {
            new CatGame2(); // Abre el juego
            dispose(); // Cierra el menú
        });
        
        // Botón Salir
        JButton btnSalir = new JButton("SALIR");
        btnSalir.setFont(new Font("Arial", Font.BOLD, 18));
        btnSalir.setBackground(new Color(220, 20, 60));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSalir.setMaximumSize(new Dimension(280, 55));
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalir.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        // Hover effect para Salir
        btnSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSalir.setBackground(new Color(255, 69, 96));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSalir.setBackground(new Color(220, 20, 60));
            }
        });
        
        btnSalir.addActionListener(e -> {
            int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que quieres salir del Cat Game 2?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            if (respuesta == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        
        // Agregar botones al panel
        panelPrincipal.add(btnIniciar);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20)));
        panelPrincipal.add(btnSalir);
        
        add(panelPrincipal, BorderLayout.CENTER);
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuCatGame2());
    }
}