package model;

import util.Ruolo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Dipendente extends Persona{

    private double stipendio;
    private LocalDate dataAssunzione;
    private Ruolo ruolo;

    public Dipendente() {}

    public Dipendente(String nome, String cognome, String cf, LocalDate dataNascita, double stipendio, Ruolo ruolo, LocalDate dataAssunzione) {
        super(nome, cognome, cf, dataNascita);
        this.stipendio = stipendio;
        this.ruolo = ruolo;
        this.dataAssunzione = dataAssunzione;
    }

    public Dipendente(Persona p, double stipendio, Ruolo ruolo, LocalDate dataAssunzione) {
        super(p);
        this.stipendio = stipendio;
        this.dataAssunzione = dataAssunzione;
        this.ruolo = ruolo;
    }

    public Dipendente(Dipendente d) {
        super(d.getNome(),d.getCognome(),d.getCf(),d.getDataNascita());
        this.stipendio = d.getStipendio();
        this.dataAssunzione = d.getDataAssunzione();
        this.ruolo = d.getRuolo();
    }


    public double getStipendio() {
        return stipendio;
    }

    public void setStipendio(double stipendio) {
        this.stipendio = stipendio;
    }

    public LocalDate getDataAssunzione() {
        return dataAssunzione;
    }

    public void setDataAssunzione(LocalDate dataAssunzione) {
        this.dataAssunzione = dataAssunzione;
    }

    public Ruolo getRuolo() {
        return ruolo;
    }

    public void setRuolo(Ruolo ruolo) {
        this.ruolo = ruolo;
    }

    @Override
    public String toString() {
        return "Dipendente{" +
                "stipendio=" + stipendio +
                ", dataAssunzione=" + dataAssunzione.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                ", ruolo=" + ruolo +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Dipendente that = (Dipendente) o;
        return Double.compare(stipendio, that.stipendio) == 0 && Objects.equals(dataAssunzione, that.dataAssunzione) && ruolo == that.ruolo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), stipendio, dataAssunzione, ruolo);
    }
}
