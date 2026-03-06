package ma.projet.beans;

import jakarta.persistence.*;



import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MariagePK implements Serializable {

    private int homme;
    private int femme;

    public MariagePK() {}

    public MariagePK(int homme, int femme) {
        this.homme = homme;
        this.femme = femme;
    }

    public int getHomme() { return homme; }
    public void setHomme(int homme) { this.homme = homme; }

    public int getFemme() { return femme; }
    public void setFemme(int femme) { this.femme = femme; }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MariagePK mariagePK = (MariagePK) o;
        return homme == mariagePK.homme && femme == mariagePK.femme;
    }

    @Override
    public int hashCode() {
        return Objects.hash(homme, femme);
    }
}

