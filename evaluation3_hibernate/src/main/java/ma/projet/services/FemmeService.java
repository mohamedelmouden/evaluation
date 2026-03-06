package ma.projet.services;

import ma.projet.beans.Femme;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class FemmeService implements IDao<Femme, Integer> {

    @Override
    public boolean create(Femme o) {
        Transaction tx = null;

        try (
                Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }


    @Override
    public boolean update(Femme o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(o);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }


    @Override
    public boolean delete(Femme o) {
        Transaction tx = null;
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.remove(session.contains(o) ? o : session.merge(o));
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }


    @Override
    public Femme findById(Integer id) {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            return session.get(Femme.class, id);
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    @Override
    public List<Femme> findAll() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            return session.createQuery("from Femme", Femme.class).list();
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public int nbrEnfantsByFemme(int femmeId, Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Object result = session.createNamedQuery("Femme.nbrEnfantsByFemme")
                    .setParameter("femmeId", femmeId)
                    .setParameter("d1", dateDebut)
                    .setParameter("d2", dateFin)
                    .uniqueResult();
            return result != null ? ((Number) result).intValue() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    public List<Femme> femmesMarieesDeuxFois() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery(
                            "Femme.femmesMarieesDeuxFois", Femme.class)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    // la methode femmes plus aggé
    public Femme findFemmePlusAgee() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Femme f ORDER BY f.dateNaissance ASC", Femme.class)
                    .setMaxResults(1)
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
  }

