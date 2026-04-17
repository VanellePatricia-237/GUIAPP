package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ToDoListe extends JFrame{
    private JList list1;
    private JPanel myPanel;
    private JTextField textField1;
    private JButton hinzufügenButton;
    private JButton löschenButton;
    private DefaultListModel<String> model;

    public ToDoListe() {
        setTitle("To-Do-Liste");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(myPanel);
        setSize(300,150);
        setVisible(true);
        model = new DefaultListModel<>();
        list1.setModel(model);
        hinzufügenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hinzufuegen();
            }
        });
        löschenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loeschen();
            }
        });
    }
    public void hinzufuegen() {
        /*try {
            model.addElement(textField1.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,"Feld ist leer!","Fehler",JOptionPane.ERROR_MESSAGE);
        }
    }Das funktioniert technisch nicht, da  model.remove(list1.getSelectedIndex()); selbst keine Exception auslöst, daher braucht man in diesem Fall keinen try Ctch Block, sondern nur if-else */
        String text = textField1.getText().trim();
        if (!text.isEmpty()){
            model.addElement(textField1.getText());
            textField1.setText("");//Nach dem Hinzufügen Textfeld leeren
        }else {
            JOptionPane.showMessageDialog(this,"Textfeld ist leer! Bitte schreiben sie eine Aufgabe","Fehler",JOptionPane.ERROR_MESSAGE);
        }
    }
    public void loeschen() {
       /* try {
            model.remove(list1.getSelectedIndex());
        } catch (ArrayIndexOutOfBoundsException ex) {
            JOptionPane.showMessageDialog(this,"wählen Sie bitte eine Aufgabe aus!", "Fehler", JOptionPane.ERROR_MESSAGE);
        }
    } Das passt auch*/
        int index = list1.getSelectedIndex();
        if (index!=-1){
            model.remove(index);
        }else{
            JOptionPane.showMessageDialog(this,"wählen Sie bitte eine Aufgabe aus!","Fehler",JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new ToDoListe();
    }
}
