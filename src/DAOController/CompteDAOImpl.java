package DAOController;

import config.CRUD;
import gestion.d.une.agence.bancaire.CompteBancaire;
import gestion.d.une.agence.bancaire.CompteCourant;
import gestion.d.une.agence.bancaire.CompteEpargne;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CompteDAOImpl implements CompteDAO {
    private CRUD crud = new CRUD();

    @Override
    public boolean insert(CompteBancaire c) {
        if (c instanceof CompteCourant) {
            CompteCourant cc = (CompteCourant) c;
            String sql = "INSERT INTO compte_courant(id, titulaire, solde, decouvert_autorise) VALUES("
                    + cc.getId() + ", '" + CRUD.esc(cc.getTitulaire()) + "', "
                    + cc.getSolde() + ", " + cc.getDecouvertAutorise() + ")";
            return crud.executeInsert(sql);
        } else if (c instanceof CompteEpargne) {
            CompteEpargne ce = (CompteEpargne) c;
            String sql = "INSERT INTO compte_epargne(id, titulaire, solde, taux_interet) VALUES("
                    + ce.getId() + ", '" + CRUD.esc(ce.getTitulaire()) + "', "
                    + ce.getSolde() + ", " + ce.getTauxInteret() + ")";
            return crud.executeInsert(sql);
        }
        return false;
    }

    @Override
    public boolean update(CompteBancaire c, int id) {
        ResultSet rs1 = crud.executeSelect("SELECT id FROM compte_courant WHERE id=" + id);
        try {
            if (rs1 != null && rs1.next()) {
                CompteCourant cc = (CompteCourant) c;
                String sql = "UPDATE compte_courant SET titulaire='" + CRUD.esc(cc.getTitulaire())
                        + "', solde=" + cc.getSolde()
                        + ", decouvert_autorise=" + cc.getDecouvertAutorise()
                        + " WHERE id=" + id;
                return crud.executeUpdate(sql);
            }
        } catch (SQLException ex) { ex.printStackTrace(); }

        ResultSet rs2 = crud.executeSelect("SELECT id FROM compte_epargne WHERE id=" + id);
        try {
            if (rs2 != null && rs2.next()) {
                CompteEpargne ce = (CompteEpargne) c;
                String sql = "UPDATE compte_epargne SET titulaire='" + CRUD.esc(ce.getTitulaire())
                        + "', solde=" + ce.getSolde()
                        + ", taux_interet=" + ce.getTauxInteret()
                        + " WHERE id=" + id;
                return crud.executeUpdate(sql);
            }
        } catch (SQLException ex) { ex.printStackTrace(); }

        return false;
    }

    @Override
    public boolean delete(int id) {
        boolean ok1 = crud.executeDelete("DELETE FROM compte_courant WHERE id=" + id);
        boolean ok2 = crud.executeDelete("DELETE FROM compte_epargne WHERE id=" + id);
        return ok1 || ok2;
    }

    @Override
    public ArrayList<CompteBancaire> select() {
        ArrayList<CompteBancaire> list = new ArrayList<>();

        ResultSet rs1 = crud.executeSelect("SELECT * FROM compte_courant");
        try {
            while (rs1 != null && rs1.next()) {
                list.add(new CompteCourant(
                        rs1.getInt("id"),
                        rs1.getString("titulaire"),
                        rs1.getDouble("solde"),
                        rs1.getDouble("decouvert_autorise")
                ));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }

        ResultSet rs2 = crud.executeSelect("SELECT * FROM compte_epargne");
        try {
            while (rs2 != null && rs2.next()) {
                list.add(new CompteEpargne(
                        rs2.getInt("id"),
                        rs2.getString("titulaire"),
                        rs2.getDouble("solde"),
                        rs2.getDouble("taux_interet")
                ));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }

        return list;
    }

    @Override
    public CompteBancaire rechercherParId(int id) {
        ResultSet rs1 = crud.executeSelect("SELECT * FROM compte_courant WHERE id=" + id);
        try {
            if (rs1 != null && rs1.next()) {
                return new CompteCourant(
                        rs1.getInt("id"),
                        rs1.getString("titulaire"),
                        rs1.getDouble("solde"),
                        rs1.getDouble("decouvert_autorise")
                );
            }
        } catch (SQLException ex) { ex.printStackTrace(); }

        ResultSet rs2 = crud.executeSelect("SELECT * FROM compte_epargne WHERE id=" + id);
        try {
            if (rs2 != null && rs2.next()) {
                return new CompteEpargne(
                        rs2.getInt("id"),
                        rs2.getString("titulaire"),
                        rs2.getDouble("solde"),
                        rs2.getDouble("taux_interet")
                );
            }
        } catch (SQLException ex) { ex.printStackTrace(); }

        return null;
    }
}