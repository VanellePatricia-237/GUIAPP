package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Set;

public class TemperaturUmrechner extends JFrame {
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JButton button1;
    private JPanel myPanel;

    public TemperaturUmrechner() {
        setTitle("Temperatur Umrechner");
        setSize(300,150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(myPanel);
        setVisible(true);

        textField2.setEditable(false);
        textField3.setEditable(false);
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                berechne();
            }
        });
    }

    public void berechne(){
        try {

            double celsius = Double.parseDouble(textField1.getText());

            double fahrenheit= (celsius*9/5)+32;
            textField2.setText(String.valueOf(fahrenheit)+"F");
            double kelvin =Math.round((celsius/273.15)+273.15);
            textField3.setText(String.valueOf(kelvin)+"K");
            textField1.setText("");
            textField1.requestFocus();
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this,"Bitte nur Zahlen eingen! Leere und Sonderzeichen sind unerlaubt!","Fehler",JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new TemperaturUmrechner();
    }
}
