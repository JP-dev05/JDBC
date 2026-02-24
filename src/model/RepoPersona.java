package model;

import java.sql.*;
import java.util.ArrayList;

public class RepoPersona {

    private Connection conn = Connessione.getConnection();
    PreparedStatement ps=null;

    public int insertPersona(Persona p)
    {
        ps=null;

        int record=0;

        String sql="insert into persone(nome,cognome,codiceFiscale,dataNascita) values(?,?,?,?)";


        try {
            ps=conn.prepareStatement(sql);
            ps.setString(1, p.getNome());
            ps.setString(2, p.getCognome());
            ps.setString(3, p.getCf());
            ps.setDate(4, Date.valueOf(p.getDataNascita()));


            record=ps.executeUpdate();//Ritorna un int che rap. il num di record inseriti

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println();
        }

        return record;
    }




    public ArrayList<Persona> getPersone()
    {
        //DQL
        ArrayList<Persona> array=new ArrayList<Persona>();
        String sql="SELECT * FROM persone WHERE id not in (SELECT id_persona FROM dipendenti)";
        ps=null;
        ResultSet rs=null;
        Persona p;

        try {
            ps=conn.prepareStatement(sql);

            rs=ps.executeQuery();

            while (rs.next()) {

                p=new Persona();
                p.setNome(rs.getString("nome"));
                p.setCognome(rs.getString("cognome"));
                p.setCf(rs.getString("codiceFiscale"));
                p.setDataNascita(rs.getDate("dataNascita").toLocalDate());
                array.add(p);

            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return array;

    }

    public Persona findPersona(String cf){
        String sql = "SELECT * FROM persone WHERE CodiceFiscale = ?";
        Persona p = null;
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1,cf);
            ResultSet rs = ps.executeQuery();
            if (!rs.isBeforeFirst()) return null;
            else rs.next();
            p = new Persona(rs.getString("nome"),rs.getString("cognome"),rs.getString("CodiceFiscale"),rs.getDate("dataNascita").toLocalDate());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    return p;
    }

    public int removePersona(String cf) {
        String sql = "DELETE FROM persone WHERE codiceFiscale = ?";
        int cancella = 0;
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, cf);
            cancella = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    return cancella;
    }

    public int updatePersona(String oldCF,Persona p){
        String sql = "UPDATE persone SET nome = ?, cognome = ?, codiceFiscale = ?, dataNascita = ? WHERE codiceFiscale = ?";
        int ret = 0;
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1,p.getNome());
            ps.setString(2,p.getCognome());
            ps.setString(3,p.getCf());
            ps.setDate(4,Date.valueOf(p.getDataNascita()));
            ps.setString(5,oldCF);

            ret = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ret;
    }

}
