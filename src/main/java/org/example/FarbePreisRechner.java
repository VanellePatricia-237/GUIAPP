package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FarbePreisRechner extends JFrame {
    private JTextArea AnzahltextArea;
    private JButton Auswählen;
    private JTextArea PreisTextArea;
    private JComboBox comboBox1;
    private JPanel mainPanel;

    public FarbePreisRechner(){
        setTitle("FarbenFernster");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 150);
        setContentPane(mainPanel);
        setVisible(true);

        AnzahltextArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                if (key==KeyEvent.VK_ENTER){
                    auswaehle();
                }
            }
        });
        Auswählen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                auswaehle();
            }
        });
     }
    public void auswaehle() {
        String farbe = comboBox1.getSelectedItem().toString();
        String textAnzahl = AnzahltextArea.getText();

        try {
            int preis = 0;
            int anzahl=Integer.parseInt(textAnzahl);
            if (farbe.equals("rot")) {
                preis = 10;
            } else if (farbe.equals("blau")) {
                preis = 8;
            } else if (farbe.equals("weiss")) {
                preis = 15;
            }
            preis= preis*anzahl;
            PreisTextArea.setText(preis + "Euro");
        }catch (Exception e){
            PreisTextArea.setText("");
            JOptionPane.showMessageDialog(this, "Bitte Zahl eingeben");
        }

    }
    public static void main(String[] args) {
        new FarbePreisRechner();
    }
}
