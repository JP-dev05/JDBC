package view;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import exceptions.RuoloNonValidoException;
import model.Dipendente;
import model.Persona;
import util.Ruolo;

public class View {


    Scanner input=new Scanner(System.in);



    public String leggiStringa(String s)
    {
        System.out.println(s);
        return input.nextLine();


    }


    public int leggiIntero(String s) {
        boolean error;
        do {
            error = false;
            System.out.println(s);
            String line = input.nextLine();
            if (!line.isBlank() && line.matches("^[0-9]+$")) return Integer.parseInt(line);
        }while (error);
        return -1;
    }

    public LocalDate leggiData(String info) {
        boolean error;
        //LocalDate d;
        do {
            try {
                error = false;
                System.out.println(info);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                return LocalDate.parse(input.nextLine(), formatter);

                //num = Integer.parseInt(input.nextLine());

            } catch (DateTimeParseException e) {
                System.out.println("Data nel formato errato, inserisci gg/mm/aaaa");
                error = true;
            }
            //return input.nextInt();
        } while (error);
        //return d;
        return null;
    }

    public double leggiDouble(String info) {
        boolean error;
        double num = 0.0;
        do {
            error = false;
            try {
                System.out.println(info);
                num = Double.parseDouble(input.nextLine());

            } catch (Exception e) {
                System.out.println("non hai inserito un numero");
                error = true;
            }
            //return input.nextInt();
        } while (error);
        return num;
    }


    public void initPersona(Persona p)
    {
        p.setNome(leggiStringa("Inserisci nome:"));
        p.setCognome(leggiStringa("Inserisci cognome:"));
        p.setCf(leggiStringa("Inserisci cf:"));
        p.setDataNascita(leggiData("inserisci data di nascita(gg/mm/aaaa):"));

        if(p instanceof Dipendente){
            ((Dipendente) p).setRuolo(submenuRuolo());
            checkStipendio(((Dipendente) p),leggiDouble("inserisci stipendio:"));
            ((Dipendente) p).setDataAssunzione(leggiData("inserisci data assunzione(gg/mm/aaaa):"));
        }
    }

    public void editPersona(Persona p){
        String val = null;
        msg("nome[" + p.getNome() + "]");
        val = leggiStringa("inserisci il nuovo valore,invio altrimenti");
        if (!val.isBlank()) p.setNome(val);

        msg("cognome[" + p.getCognome() + "]");
        val = leggiStringa("inserisci il nuovo valore,invio altrimenti");
        if (!val.isBlank()) p.setCognome(val);

        msg("cf[" + p.getCf() + "]");
        val = leggiStringa("inserisci il nuovo valore,invio altrimenti");
        if (!val.isBlank()) p.setCf(val);

        msg("data di nascita[" + p.getDataNascita().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "]");
        val = leggiStringa("inserisci il nuovo valore(gg/mm/aaaa),invio altrimenti");
        if (!val.isBlank()) p.setDataNascita(LocalDate.parse(val, DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        if(p instanceof Dipendente){
            msg("ruolo[" + ((Dipendente) p).getRuolo() + "]");
            val = leggiStringa("cambiare ruolo? SI/NO");
            if (val.equalsIgnoreCase("si")) ((Dipendente) p).setRuolo(submenuRuolo());

            boolean error;
            do {
               error = false;
               msg("stipendio[" + ((Dipendente) p).getStipendio() + "]");
               val = leggiStringa("inserisci il nuovo valore,invio altrimenti");
               try{
                   if (!val.isBlank()) checkStipendio((Dipendente) p, Double.parseDouble(val));
               }catch (IllegalArgumentException e){
                   msg(e.getMessage());
                   error = true;
               }
           }while(error);


            msg("data di assunzione[" + ((Dipendente) p).getDataAssunzione().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "]");
            val = leggiStringa("inserisci il nuovo valore(gg/mm/aaaa),invio altrimenti");
            if (!val.isBlank()) ((Dipendente) p).setDataAssunzione(LocalDate.parse(val, DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        }
    }

    public Ruolo submenuRuolo() {
        boolean error;
        Ruolo r = null;
        do {
            error = false;
            System.out.println("***RUOLI DISPONIBILI***");

            for (int i = 0; i < Ruolo.values().length; i++) {
                System.out.println((i+1) + ")" + Ruolo.values()[i].toString());

            }
            // for(Ruolo r : Ruolo.values()) System.out.println(r.toString());

            int scelta = leggiIntero("Inserisci il ruolo: ");
            try {
                return switch (scelta) {
                    case 1, 2, 3, 4-> Ruolo.values()[scelta - 1];
                    default -> throw new RuoloNonValidoException("Ruolo non valido");
                };

            } catch (RuoloNonValidoException e) {
                System.out.println(e.getMessage());
                error = true;
            }

        }while(error);
        return r;
    }
    
    
    public void stampaPersone(ArrayList<Persona> array)
    {
        //System.out.println(array);
        for (Persona p : array)
            System.out.println(p);

    }

    public void stampaDipendenti(ArrayList<Dipendente> array)
    {
        for (Dipendente p : array)
            System.out.println(p);
    }


    public void msg(String s)
    {
        System.out.println(s);
    }


    public int menu()
    {
        System.out.println("MENU");
        System.out.println("1)Inserisci ");
        System.out.println("2)Stampa tutto");
        System.out.println("3)Cerca tramite CF");
        System.out.println("4)Elimina tramite CF");
        System.out.println("5)Modifica tramite CF");
        System.out.println("0) ESCI");

        return leggiIntero("Fai una scelta:");



    }

    public int submenuTipo(String tipo) {
        switch(tipo){
            case "full":
                System.out.println("***TIPI DI UTENTE***");
                System.out.println("1) Persona");
                System.out.println("2) Dipendente");
                System.out.println("3) Manager");
                break;

            case "no1":
                System.out.println("1) Dipendente");
                System.out.println("2) Manager");
                break;

            case "no3":
                System.out.println("***TIPI DI UTENTE***");
                System.out.println("1) Persona");
                System.out.println("2) Dipendente");
                break;

        }


        return leggiIntero("Inserisci il tipo: ");
    }

    public int submenuStampa(){
        System.out.println("***STAMPE DISPONIBILI***");
        System.out.println("1) solo persone");
        System.out.println("2) solo dipendenti");
        System.out.println("3) tutti");

        return leggiIntero("fai una scelta:");
    }


    public void checkStipendio(Dipendente d, Double s) throws IllegalArgumentException{
        switch (d.getRuolo()){
            case PROGRAMMATORE -> {
                if (s < 1200 || s > 1500)
                    throw new IllegalArgumentException("Lo stipendio deve essere tra 1200 e 1500");
                else d.setStipendio(s);
            }

            case PROJECT_MANAGER -> {
                if (s < 1500 || s > 1700)
                    throw new IllegalArgumentException("Lo stipendio deve essere tra 1500 e 1700");
                else d.setStipendio(s);
            }
            case TEAM_LEADER -> {
                if (s < 1700 || s > 1900)
                    throw new IllegalArgumentException("Lo stipendio deve essere tra 1700 e 1900");
                else d.setStipendio(s);
            }
            case TOP_MANAGER -> {
                if (s < 1900 || s > 2500)
                    throw new IllegalArgumentException("Lo stipendio deve essere tra 1900 e 2500");
                else d.setStipendio(s);
            }

        }

    }

}
