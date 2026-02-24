package controller;

import model.Dipendente;
import model.Persona;
import model.RepoDipendente;
import model.RepoPersona;
import view.View;

public class Avvio {

    public static void main(String[] args) {

        View v=new View();
        RepoPersona repoPers=new RepoPersona();
        RepoDipendente repoDip=new RepoDipendente();
        boolean flag=true;
        Persona p = null;
        Dipendente d = null;
        int tipo;

        do {
            switch (v.menu()){
                case 1: //Inserimento
                    tipo = v.submenuTipo("no3");
                    switch (tipo) {
                        case 1:
                            p = new Persona();
                            v.initPersona(p);
                            //System.out.println(p);
                            if(repoPers.insertPersona(p) > 0) v.msg("[INSERIMENTO RIUSCITO]");
                            else v.msg("[INSERIMENTO FALLITO]");
                            break;
                        case 2:
                            d = new Dipendente();
                            v.initPersona(d);
                            //System.out.println(p);
                            if(repoDip.insertDipendente(d) > 0) v.msg("[INSERIMENTO RIUSCITO]");
                            else v.msg("[INSERIMENTO FALLITO]");
                            break;
                    }
                    break;
                case 2: //Stampa tutto
                    switch(v.submenuStampa()){
                        case 1://stampa persone
                            v.stampaPersone(repoPers.getPersone());
                            break;
                        case 2://stampa dipendenti
                            v.stampaDipendenti(repoDip.getDipendenti());
                            break;
                        case 3:
                            v.stampaPersone(repoDip.getAll());
                            break;


                    }
                    break;

                case 3: // cerca tramite CF
                    String cod = v.leggiStringa("Inserisci il CF da eliminare:");
                    p = repoDip.findDipendente(cod);
                    if(p == null) {
                        p = repoPers.findPersona(cod);
                        if (p == null) v.msg("persona non presente");
                        else v.msg("trovato: " + p);
                    }else v.msg("trovato: " + p);
                    break;
                case 4: //elimina tramite CF
                    cod = v.leggiStringa("Inserisci il CF da eliminare:");
                    if(repoDip.findDipendente(cod) == null) {
                        if (repoPers.findPersona(cod) == null) v.msg("persona non presente");
                        else if (repoPers.removePersona(cod) > 0) v.msg("[RIMOZIONE EFFETTUATA]");
                    }
                    else if(repoDip.removeDipendente(cod) > 0) v.msg("[RIMOZIONE EFFETTUATA]");

                    break;

                case 5:
                    cod = v.leggiStringa("Inserisci il CF da modificare:");
                    Persona clone;
                    d = repoDip.findDipendente(cod);
                    if(d == null) {//se non trovo il dipendente
                        p = repoPers.findPersona(cod);
                        if (p == null) {//se non trovo la persona
                            v.msg("persona non presente");
                        }else{
                            //trovata persona
                            clone = new Persona(p);
                            v.editPersona(clone);
                            if (!clone.equals(p) && v.leggiStringa("Conferma modifiche?SI/NO").equalsIgnoreCase("si")) {
                                if (repoPers.updatePersona(p.getCf(), clone) > 0) {
                                    v.msg("persona aggiornata con successo");
                                }
                            }

                        }

                    }else {
                        //trovato dipendente
                        clone = new Dipendente(d);
                        v.editPersona(clone);
                        if (!clone.equals(d) && v.leggiStringa("Conferma modifiche?SI/NO").equalsIgnoreCase("si")) {
                            if (repoDip.updateDipendente((Dipendente) clone, d.getCf()) > 0)
                                v.msg("persona aggiornata con successo");
                        }
                    }
                    break;

                case 0:
                    //ESCI
                    flag=false;
                    break;
                case -1:
                default:
                    v.msg("Scelta non valida!");

            }


        } while (flag);



        }

    }
