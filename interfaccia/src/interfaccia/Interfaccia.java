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
        List<Persona> Persone = new ArrayList<>(List.of(
            new Persona("PAOLUCCI SARA", 2008, 7, 1),
            new Persona("TRIVELLA AUGUSTO", 2008, 5, 6),
            new Persona("LLESHI ALESSANDRO", 2008, 11, 8),
            new Persona("ARCALENI DANIELE", 2008, 3, 9),
            new Persona("BIANCONI YURI NABIL", 2009, 1, 11),
            new Persona("PECORELLI DAVIDE", 2008, 12, 11),
            new Persona("BERNICCHI DAVIDE MARIA", 2008, 8, 15),
            new Persona("MIRICA DANIEL", 2008, 1, 16),
            new Persona("RICCI DAVIDE", 2008, 3, 16),
            new Persona("ONORATI NICOLO'", 2008, 7, 16),
            new Persona("LIN ELENA", 2007, 10, 16),
            new Persona("NARDI EDOARDO", 2008, 3, 17),
            new Persona("CAIBUGATTI RUBEN", 2009, 1, 21),
            new Persona("CASTELLARI LORENZO", 2008, 8, 21),
            new Persona("FICARRA GABRIELE", 2008, 11, 22),
            new Persona("POLENZANI PIETRO", 2008, 2, 23),
            new Persona("BRACCALENTI LEONARDO", 2008, 4, 24),
            new Persona("PASQUI FILIPPO", 2008, 5, 24),
            new Persona("MONTEDORI RICCARDO", 2008, 10, 24),
            new Persona("CUCCHIARINI CESARE", 2008, 9, 26),
            new Persona("GROTTELLI GABRIELE", 2008, 8, 29),
            new Persona("PAZZAGLI ANGELICA", 2008, 12, 30)
        ));
        Collections.sort(Persone);
        
        System.out.println("Persone ordinate per giorno del mese di nascita:");
        for (Persona s : Persone) {
            System.out.printf("- Nome: %s, Data di Nascita: %s%n",
            s.nome, s.dataDiNascita.toString());
        }
    }
    
}
