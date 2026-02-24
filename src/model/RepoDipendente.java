package model;

import util.Ruolo;

import java.sql.*;
import java.util.ArrayList;

public class RepoDipendente {

    private Connection conn = Connessione.getConnection();
    PreparedStatement ps=null;

    public int insertDipendente(Dipendente d)
    {
        ps=null;

        int record=0;

        String sql="insert into persone(nome,cognome,codiceFiscale,dataNascita) values(?,?,?,?)";
        String sql2="insert into dipendenti(id_persona,dataAssunzione,ruolo,stipendio) values(?,?,?,?)";
        try {
            //1 query
            ps=conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, d.getNome());
            ps.setString(2, d.getCognome());
            ps.setString(3, d.getCf());
            ps.setDate(4, Date.valueOf(d.getDataNascita()));
            record=ps.executeUpdate();             //Ritorna un int che rap  il num di record inseriti
            long key = -1L;

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) key = rs.getLong(1);


            //2 query
            ps=conn.prepareStatement(sql2);
            ps.setLong(1, key);
            ps.setDate(2, Date.valueOf(d.getDataAssunzione()));
            ps.setString(3, d.getRuolo().name());
            ps.setDouble(4, d.getStipendio());
            record += ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println();
        }

        return record;
    }

    public ArrayList<Dipendente> getDipendenti(){
        //DQL
        ArrayList<Dipendente> array=new ArrayList<>();
        String sql="SELECT * FROM  persone JOIN dipendenti ON persone.id = dipendenti.id_persona";
        ps=null;
        ResultSet rs=null;
        Dipendente p;

        try {
            ps=conn.prepareStatement(sql);

            rs=ps.executeQuery();

            while (rs.next()) {

                p=new Dipendente();
                p.setNome(rs.getString("nome"));
                p.setCognome(rs.getString("cognome"));
                p.setCf(rs.getString("codiceFiscale"));
                p.setDataNascita(rs.getDate("dataNascita").toLocalDate());
                p.setStipendio(rs.getDouble("stipendio"));
                p.setRuolo(Ruolo.valueOf(rs.getString("ruolo").toUpperCase()));
                p.setDataAssunzione(rs.getDate("dataAssunzione").toLocalDate());
                array.add(p);

            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return array;

    }

    public Dipendente findDipendente(String cf){
        String sql = "SELECT * FROM persone JOIN dipendenti on persone.id = dipendenti.id_persona WHERE codiceFiscale = ?";
        Dipendente p = null;
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1,cf);
            ResultSet rs = ps.executeQuery();
            if (!rs.isBeforeFirst()) return null;
            else rs.next();
            p = new Dipendente();
            p.setNome(rs.getString("nome"));
            p.setCognome(rs.getString("cognome"));
            p.setCf(rs.getString("codiceFiscale"));
            p.setDataNascita(rs.getDate("dataNascita").toLocalDate());
            p.setStipendio(rs.getDouble("stipendio"));
            p.setRuolo(Ruolo.valueOf(rs.getString("ruolo").toUpperCase()));
            p.setDataAssunzione(rs.getDate("dataAssunzione").toLocalDate());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }

    public int removeDipendente(String cf) {
        String sql1 = "SELECT id FROM persone WHERE codiceFiscale = ?";
        String sql2 = "DELETE FROM dipendenti WHERE id_persona = ?";
        String sql3 = "DELETE FROM persone WHERE codiceFiscale = ?";
        int cancella = 0;
        try {//trovo il dipendente
            ps = conn.prepareStatement(sql1);
            ps.setString(1, cf);
            ResultSet rs = ps.executeQuery();
            if (!rs.isBeforeFirst()) return -1;
            else rs.next();
            //recupero id
            int id = rs.getInt("id");
            //elimina il dipendente con persona_id = id
            ps = conn.prepareStatement(sql2);
            ps.setInt(1, id);
            cancella = ps.executeUpdate();

            //elimina il lato persona
            ps = conn.prepareStatement(sql3);
            ps.setString(1, cf);
            cancella += ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cancella;
    }

    public ArrayList<Persona> getAll(){
        //DQL
        ArrayList<Persona> array=new ArrayList<>();
        String sql="SELECT * FROM persone LEFT JOIN dipendenti ON persone.id = dipendenti.id_persona";
        ps=null;
        ResultSet rs=null;
        Persona p;

        try {
            ps=conn.prepareStatement(sql);

            rs=ps.executeQuery();

            int persID;
            while (rs.next()) {
                persID = rs.getInt("id_persona");
                if(rs.wasNull()) {
                    p = new Persona();
                    p.setNome(rs.getString("nome"));
                    p.setCognome(rs.getString("cognome"));
                    p.setCf(rs.getString("codiceFiscale"));
                    p.setDataNascita(rs.getDate("dataNascita").toLocalDate());
                }else{
                    p=new Dipendente();
                    p.setNome(rs.getString("nome"));
                    p.setCognome(rs.getString("cognome"));
                    p.setCf(rs.getString("codiceFiscale"));
                    p.setDataNascita(rs.getDate("dataNascita").toLocalDate());
                    ((Dipendente) p).setStipendio(rs.getDouble("stipendio"));
                    ((Dipendente) p).setRuolo(Ruolo.valueOf(rs.getString("ruolo").toUpperCase()));
                    ((Dipendente) p).setDataAssunzione(rs.getDate("dataAssunzione").toLocalDate());
                }
                array.add(p);
            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return array;

    }

    public int updateDipendente(Dipendente d,String oldCF){
        String sql1 = "SELECT id FROM persone WHERE codiceFiscale = ?";
        String sql2 = "UPDATE persone SET nome = ?, cognome = ?, codiceFiscale = ?, dataNascita = ? WHERE codiceFiscale = ?";
        String sql3 = "UPDATE dipendenti SET ruolo = ?, stipendio = ?, dataAssunzione = ? WHERE id_persona = ?";
        int ret = 0;
        try {
            ps = conn.prepareStatement(sql1);
            ps.setString(1, oldCF);
            ResultSet rs = ps.executeQuery();
            if (!rs.isBeforeFirst()) return -1;
            else rs.next();
            //recupero id
            int id = rs.getInt("id");
            //update tabella utenti
            ps = conn.prepareStatement(sql2);
            ps.setString(1,d.getNome());
            ps.setString(2,d.getCognome());
            ps.setString(3,d.getCf());
            ps.setDate(4,Date.valueOf(d.getDataNascita()));
            ps.setString(5,oldCF);
            ret = ps.executeUpdate();
            //update tabella dipendenti
            ps = conn.prepareStatement(sql3);
            ps.setString(1,d.getRuolo().name());
            ps.setDouble(2,d.getStipendio());
            ps.setDate(3,Date.valueOf(d.getDataAssunzione()));
            ps.setInt(4,id);
            ret += ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ret;
    }

}
