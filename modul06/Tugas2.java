/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modul06;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Ahfaz
 */
public class Tugas2 extends JFrame {

    private JLabel labelCelcius;
    private JTextField inputCelcius;
    private JButton tombolKonversi;
    private JLabel labelFahrenheit;
    private JLabel labelHasil;

    public Tugas2() {
        setTitle("Konverter Suhu");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new FlowLayout());
       
        labelCelcius = new JLabel("Celcius:");
        inputCelcius = new JTextField(10);
        tombolKonversi = new JButton("Konversi"); 
        labelFahrenheit = new JLabel("Fahrenheit:"); 
        labelHasil = new JLabel("...");          

        
        ActionListener listenerKonversi = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String input = inputCelcius.getText();
                    double celcius = Double.parseDouble(input);
                    double fahrenheit = (celcius * 9.0 / 5.0) + 32.0;
                    labelHasil.setText(String.format("%.2f", fahrenheit));
                } catch (NumberFormatException ex) {
                    labelHasil.setText("Input salah!");
                }
            }
        };

        tombolKonversi.addActionListener(listenerKonversi);

        add(labelCelcius);
        add(inputCelcius);
        add(tombolKonversi);
        add(labelFahrenheit);
        add(labelHasil);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Tugas2 app = new Tugas2();
                app.setVisible(true);
            }
        });
    }
}