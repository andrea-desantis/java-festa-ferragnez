package com.ferragnez.party;

import java.util.Scanner;

public class CheckGuest {
    public static void main(String[] args) {

        String[] invitati = { "Dua Lipa", "Paris Hilton", " Manuel Agnelli", "J-Ax", "Francesco Totti", "Ilary Blasi",
                "Bebe Vio", "Luis", "Pardis Zarei", "Martina Maccherone", "Rachel Zeilic" };

        Scanner in = new Scanner(System.in);

        System.out.println("Buonasera, inserire il nome per verificare la presenza in lista: ");
        String nome = in.nextLine();

        boolean presenza = false;
        for (int i = 0; i < invitati.length; i++) {
            if (invitati[i].equals(nome)) {
                presenza = true;
                i = invitati.length;
            } else {
                presenza = false;
            }
        }

        if (presenza == true) {
            System.out.println("Prego, entri pure");
        } else {
            System.out.println("Lei non è presente, non può entrare");
        }

    }

}
