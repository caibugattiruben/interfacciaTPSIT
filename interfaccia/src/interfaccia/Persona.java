/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaccia;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author ruben
 */
public class Persona implements Comparable<Persona>{
    private String nome;
    private LocalDate dataDiNascita;
    private DateTimeFormatter dataFormattata = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Persona(String nome, LocalDate dataDiNascita) {
        this.nome = nome;
        this.dataDiNascita = dataDiNascita;
    }

    @Override
    public int compareTo(Persona s) {
        int cmp = Integer.compare(this.dataDiNascita.getDayOfMonth(), s.dataDiNascita.getDayOfMonth());
        if (cmp != 0) {
            return cmp;
        }
        cmp = Integer.compare(this.dataDiNascita.getMonthValue(), s.dataDiNascita.getMonthValue());
        if(cmp != 0) {
            return cmp;
        }
        return this.nome.toUpperCase().compareTo(s.nome.toUpperCase());
    }

    @Override
    public String toString() {
        return "Studente{"+nome + ", " + dataDiNascita.format(dataFormattata)+"}";
    }
}
