package ma.projet.beans;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "femme")
@NamedNativeQuery(
        name = "Femme.nbrEnfantsByFemme",
        query = "SELECT SUM(m.nbrEnfant) FROM mariage m " +
                "WHERE m.femme = :femmeId " +
                "AND m.dateDebut BETWEEN :d1 AND :d2"
)
@NamedQuery(
        name = "Femme.femmesMarieesDeuxFois",
        query = "SELECT m.femme FROM Mariage m " +
                "GROUP BY m.pk.femme " +
                "HAVING COUNT(m.pk.femme) >= 2"
)

public class Femme extends Personne {

    @OneToMany(mappedBy = "femme", cascade = CascadeType.ALL)
    private List<Mariage> mariages;

    public Femme() {}

    public Femme(String nom, String prenom, String telephone,
                 String adresse, Date dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() { return mariages; }
    public void setMariages(List<Mariage> mariages) { this.mariages = mariages; }
}