package ma.projet.classes;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;


@Embeddable
public class LigneCommendeProduitPK  implements Serializable {
    private int commende;
    private int produit;

    public LigneCommendeProduitPK() {}
    public LigneCommendeProduitPK(int commende, int produit) {
        this.commende = commende;
        this.produit = produit;
    }

    public int getCommende() {
        return commende;
    }

    public void setCommende(int commende) {
        this.commende = commende;
    }

    public int getProduit() {
        return produit;
    }

    public void setProduit(int produit) {
        this.produit = produit;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LigneCommendeProduitPK)) return false;
        LigneCommendeProduitPK that = (LigneCommendeProduitPK) o;
        return commende==that.commende &&
                produit==that.produit;

    }
    @Override
    public int hashCode() {
        return Objects.hash(commende, produit);
    }
}