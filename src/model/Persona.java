package model;


import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Persona {

    private String nome;
    private String cognome;
    private String cf;
    private LocalDate dataNascita;

    public Persona() {}

    public Persona(String nome, String cognome, String cf,LocalDate dataNascita) {
        this.nome = nome;
        this.cognome = cognome;
        this.cf = cf;
        this.dataNascita = dataNascita;
    }

    public Persona(Persona p) {
        this.nome = p.getNome();
        this.cognome = p.getCognome();
        this.cf = p.getCf();
        this.dataNascita = p.getDataNascita();

    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCognome() {
        return cognome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public String getCf() {
        return cf;
    }
    public void setCf(String cf) {
        this.cf = cf;
    }
    public LocalDate getDataNascita() {
        return dataNascita;
    }
    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
    }

    public int getEta(){
        return Period.between(dataNascita,LocalDate.now()).getYears();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Persona persona = (Persona) o;
        return Objects.equals(nome, persona.nome) && Objects.equals(cognome, persona.cognome) && Objects.equals(cf, persona.cf) && Objects.equals(dataNascita, persona.dataNascita);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, cognome, cf, dataNascita);
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", cf='" + cf + '\'' +
                ", dataNascita=" + dataNascita.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                ", eta'=" + getEta() + '\'' +
                '}';
    }
}

