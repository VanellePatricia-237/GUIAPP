package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class VolumeBerechner extends JFrame{
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JButton berechneButton;
    private JTextField textField4;
    private JPanel myPanel;
    private JTextField textField5;

    public VolumeBerechner() {
        setTitle("Volumenberechner");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(myPanel);
        setVisible(true);

        berechneButton.addActionListener(e -> textField2.requestFocus() );
        textField3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        textField2.addActionListener(e -> textField1.requestFocus());
        textField1.addActionListener(e -> berechne());
        berechneButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                berechne();
            }
        });
    }
    public void berechne() {
        try {

            double laenge = Double.parseDouble(textField3.getText());
            double breite = Double.parseDouble(textField2.getText());
            double hoehe = Double.parseDouble(textField1.getText());
            double volume = laenge * breite * hoehe;
            textField4.setText(String.valueOf(volume) + "cm³");
            textField5.setText(String.valueOf(volume / 1000000) + "m³");
        }catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Bitte nur Zahlen eingeben!!","Fehler", JOptionPane.ERROR_MESSAGE);
        }

    }

    public static void main(String[] args) {
        new VolumeBerechner();
    }
}
