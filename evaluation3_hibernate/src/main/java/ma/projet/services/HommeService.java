package ma.projet.services;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


public class HommeService implements IDao<Homme, Integer> {
    @Override
    public boolean create(Homme o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Homme o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Homme o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(session.contains(o) ? o : session.merge(o));
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Homme findById(Integer id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Homme.class, id);
        }
    }

    @Override
    public List<Homme> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Homme", Homme.class).list();
        }
    }


    public List<Femme> findEpousesByHomme(int hommeId, Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {


            return session.createQuery(
                            "select m.femme from Mariage m where m.pk.homme = :hommeId and m.dateDebut between :d1 and :d2", Femme.class)
                    .setParameter("hommeId", hommeId)
                    .setParameter("d1", dateDebut)
                    .setParameter("d2", dateFin)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public List<Homme> findHommeMariesAQuatreFemmes(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Homme> cq = cb.createQuery(Homme.class);
            Root<Mariage> mariage = cq.from(Mariage.class);
            Join<Mariage, Homme> homme = mariage.join("homme");
            cq.select(homme)
                    .where(cb.between(mariage.get("dateDebut"),dateDebut,dateFin))
                    .groupBy(homme)
                    .having(cb.equal(cb.count(mariage.get("femme")),4L));
            return session.createQuery(cq).list();

        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public void afficherMariagesHomme(int hommeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Homme homme = session.get(Homme.class, hommeId);
            System.out.println("Nom : " + homme.getNom().toUpperCase()
                    + " " + homme.getPrenom().toUpperCase());


            List<Mariage> enCours = session.createQuery(
                            "FROM Mariage m WHERE m.pk.homme = :hommeId " +
                                    "AND m.dateFin IS NULL", Mariage.class)
                    .setParameter("hommeId", hommeId)
                    .list();

            System.out.println("Mariages En Cours :");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            int i = 1;
            for (Mariage m : enCours) {
                Femme f = session.get(Femme.class, m.getPk().getFemme());
                System.out.println(i + ". Femme : "
                        + f.getNom().toUpperCase() + " " + f.getPrenom().toUpperCase()
                        + "   Date Début : " + sdf.format(m.getDateDebut())
                        + "   Nbr Enfants : " + m.getNbrEnfant());
                i++;
            }


            List<Mariage> echoues = session.createQuery(
                            "FROM Mariage m WHERE m.pk.homme = :hommeId " +
                                    "AND m.dateFin IS NOT NULL", Mariage.class)
                    .setParameter("hommeId", hommeId)
                    .list();

            System.out.println("\nMariages échoués :");
            int j = 1;
            for (Mariage m : echoues) {
                Femme f = session.get(Femme.class, m.getPk().getFemme());
                System.out.println(j + ". Femme : "
                        + f.getNom().toUpperCase() + " " + f.getPrenom().toUpperCase()
                        + "   Date Début : " + sdf.format(m.getDateDebut())
                        + "\n   Date Fin : " + sdf.format(m.getDateFin())
                        + "   Nbr Enfants : " + m.getNbrEnfant());
                j++;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}