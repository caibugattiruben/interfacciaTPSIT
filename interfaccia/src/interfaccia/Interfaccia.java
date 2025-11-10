/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfaccia;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author ruben
 */
public class Interfaccia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Persona> persone = new ArrayList<>();
        persone.add(new Persona("ARCALENI DANIELE", LocalDate.of(2008, 3, 9)));
        persone.add(new Persona("BERNICCHI DAVIDE MARIA", LocalDate.of(2008, 8, 15)));
        persone.add(new Persona("BIANCONI YURI NABIL", LocalDate.of(2009, 1, 11)));
        persone.add(new Persona("BRACCALENTI LEONARDO", LocalDate.of(2008, 4, 24)));
        persone.add(new Persona("CAIBUGATTI RUBEN", LocalDate.of(2009, 1, 21)));
        persone.add(new Persona("CASTELLARI LORENZO", LocalDate.of(2008, 8, 21)));
        persone.add(new Persona("CUCCHIARINI CESARE", LocalDate.of(2008, 9, 26)));
        persone.add(new Persona("FICARRA GABRIELE", LocalDate.of(2008, 11, 22)));
        persone.add(new Persona("GROTTELLI GABRIELE", LocalDate.of(2008, 8, 29)));
        persone.add(new Persona("LLESHI ALESSANDRO", LocalDate.of(2008, 11, 8)));
        persone.add(new Persona("LIN ELENA", LocalDate.of(2007, 10, 16)));
        persone.add(new Persona("MIRICA DANIEL", LocalDate.of(2008, 1, 16)));
        persone.add(new Persona("MONTEDORI RICCARDO", LocalDate.of(2008, 10, 24)));
        persone.add(new Persona("NARDI EDOARDO", LocalDate.of(2008, 3, 17)));
        persone.add(new Persona("ONORATI NICOLO'", LocalDate.of(2008, 7, 16)));
        persone.add(new Persona("PASQUI FILIPPO", LocalDate.of(2008, 5, 24)));
        persone.add(new Persona("PAOLUCCI SARA", LocalDate.of(2008, 7, 1)));
        persone.add(new Persona("PECORELLI DAVIDE", LocalDate.of(2008, 12, 11)));
        persone.add(new Persona("POLENZANI PIETRO", LocalDate.of(2008, 2, 23)));
        persone.add(new Persona("RICCI DAVIDE", LocalDate.of(2008, 3, 16)));
        persone.add(new Persona("TRIVELLA AUGUSTO", LocalDate.of(2008, 5, 6)));

        // Ordinamento della lista
        Collections.sort(persone);

        // Stampa della lista ordinata
        System.out.println("Persone ordinate per giorno del mese di nascita:");
        for (Persona persona : persone) {
            System.out.println("Nome: "+persona);
        }
    }
    
}
