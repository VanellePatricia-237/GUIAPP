package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {
    private JTextField textFieldZahl1;
    private JTextField textFieldZahl2;
    private JLabel ergebnisLabel;
    private JTextField ergebnistextField;
    private JButton button1;
    private JButton button2;
    private JButton button3;
    private JButton button4;
    private JPanel myPanel;

    double zahl1;
    double zahl2;

    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 150);
        setContentPane(myPanel);
        setVisible(true);
        ergebnistextField.setEditable(false);

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                add();

            }
        });
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                substract();
            }
        });
        button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                multiply();
            }
        });
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                devide();
            }
        });
    }

    public boolean leseEingabe() {
        try {
            zahl1 = Double.parseDouble(textFieldZahl1.getText());
            zahl2 = Double.parseDouble(textFieldZahl2.getText());
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Bitte nur Zahlen eingen! Keine Buchstagen, Sonder- oder leerzeichen eingen!");
            return false;
        }
    }
    public void add(){
        if (leseEingabe()){
            ergebnistextField.setText(String.valueOf(zahl1+zahl2));
        }
    }

    public void substract(){
        if (leseEingabe()){
            ergebnistextField.setText(String.valueOf(zahl1-zahl2));
        }
    }
    public void multiply(){
        if (leseEingabe()){
            ergebnistextField.setText(String.valueOf(zahl1*zahl2));

        }
    }
    public void devide() {
        if (leseEingabe()) {
            try {
                ergebnistextField.setText(String.valueOf(zahl1/zahl2));
            }catch (ArithmeticException e){
                JOptionPane.showMessageDialog(this, "Division durch Null nicht möglich!", "Fehler", JOptionPane.ERROR_MESSAGE);
            }
        }
    }



    public static void main(String[] args) {
        new Calculator();
    }
}
