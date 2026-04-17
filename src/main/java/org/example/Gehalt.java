package org.example;

public class Gehalt {

    public static void main(String[] args) {
        double gehalt = 3500.0;



        for (int jahr=1; jahr<=65; jahr+=2){
               gehalt = (gehalt * 2 / 100) + gehalt;

            if (jahr==10){
                gehalt=(gehalt*30/100)+ gehalt;
                System.out.println();
            }
            if (jahr==25){
                gehalt=(gehalt*40/100)+ gehalt;
            }

            System.out.println("Gehalt nach "+jahr+"Jahre= "+ Math.round(gehalt*100.0)/100.0);
        }
    }
}
