package ma.projet.classes;
import jakarta.persistence.*;


import java.util.*;




@Entity
@Table(name = "commende")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private Date date;

    @OneToMany(mappedBy = "commende",cascade = CascadeType.ALL)
    private List<LigneCommandeProduit>  ligne;

    public Commande() {}
    public Commande(Date date) {
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<LigneCommandeProduit> getLigne() {
        return ligne;
    }

    public void setLigne(List<LigneCommandeProduit> ligne) {
        this.ligne = ligne;
    }
}
