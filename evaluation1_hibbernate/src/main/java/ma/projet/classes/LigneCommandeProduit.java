package ma.projet.classes;
import jakarta.persistence.*;

@Entity
@Table(name = "ligne_commende_produit")
public class LigneCommandeProduit {

    @EmbeddedId
    private LigneCommendeProduitPK pk;
    private int quantite;

    @ManyToOne
    @JoinColumn(name = "commende_id",insertable = false, updatable = false )
    private Commande commende;

    @ManyToOne
    @JoinColumn(name = "produit_id", insertable = false, updatable = false)
    private Produit produit;
    public LigneCommandeProduit() {}
    public LigneCommandeProduit(int quantite, Commande commende, Produit produit) {
        this.quantite = quantite;
        this.commende = commende;
        this.produit = produit;

    }

    public LigneCommendeProduitPK getPk() {
        return pk;
    }

    public void setPk(LigneCommendeProduitPK pk) {
        this.pk = pk;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Commande getCommende() {
        return commende;
    }

    public void setCommende(Commande commende) {
        this.commende = commende;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }
}
