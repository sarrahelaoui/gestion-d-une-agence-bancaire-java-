package DAOController;

import gestion.d.une.agence.bancaire.CompteBancaire;

public interface CompteDAO extends DAO<CompteBancaire> {
    CompteBancaire rechercherParId(int id);
}