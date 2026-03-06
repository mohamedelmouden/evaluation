package ma.projet;

import ma.projet.classes.*;
import ma.projet.service.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        EmployeService employeService = new EmployeService();
        ProjetService projetService = new ProjetService();
        TacheService tacheService = new TacheService();
        EmployeTacheService etService = new EmployeTacheService();


        Employe e1 = new Employe("Alami", "Mohamed", "0612345678");
        Employe e2 = new Employe("Benali", "Sara", "0698765432");
        employeService.create(e1);
        employeService.create(e2);
        System.out.println("Employés créés");


        Projet proj1 = new Projet("Gestion de stock",
                sdf.parse("14/01/2013"), sdf.parse("14/12/2013"), e1);
        Projet proj2 = new Projet("Gestion RH",
                sdf.parse("01/03/2024"), sdf.parse("01/09/2024"), e2);
        projetService.create(proj1);
        projetService.create(proj2);
        System.out.println("Projets créés");


        Tache t1 = new Tache("Analyse",
                sdf.parse("01/02/2025"), sdf.parse("28/02/2025"), 1500, proj1);
        Tache t2 = new Tache("Conception",
                sdf.parse("01/03/2025"), sdf.parse("31/03/2025"), 2000, proj1);
        Tache t3 = new Tache("Développement",
                sdf.parse("01/04/2025"), sdf.parse("30/04/2025"), 800, proj1);
        tacheService.create(t1);
        tacheService.create(t2);
        tacheService.create(t3);
        System.out.println("Tâches créées");


        EmployeTachePK pk1 = new EmployeTachePK(e1.getId(), t1.getId());
        EmployeTachePK pk2 = new EmployeTachePK(e1.getId(), t2.getId());
        EmployeTachePK pk3 = new EmployeTachePK(e2.getId(), t3.getId());

        EmployeTache et1 = new EmployeTache(pk1,
                sdf.parse("10/02/2013"), sdf.parse("20/02/2013"));
        EmployeTache et2 = new EmployeTache(pk2,
                sdf.parse("10/03/2013"), sdf.parse("15/03/2013"));
        EmployeTache et3 = new EmployeTache(pk3,
                sdf.parse("10/04/2013"), sdf.parse("25/04/2013"));

        etService.create(et1);
        etService.create(et2);
        etService.create(et3);
        System.out.println("Affectations créées");

        System.out.println( e1.getNom());
        List<Tache> tachesEmploye = employeService.findTachesByEmploye(e1.getId());
        for (Tache t : tachesEmploye) {
            System.out.println("Tâche : " + t.getNom() + " | Prix : " + t.getPrix() + " DH");
        }

        System.out.println(e1.getNom() );
        List<Projet> projetsEmploye = employeService.findProjetsByEmploye(e1.getId());
        for (Projet p : projetsEmploye) {
            System.out.println("Projet : " + p.getNom());
        }

        System.out.println( proj1.getNom());
        List<Tache> tachesProjet = projetService.findTachesByProjet(proj1.getId());
        System.out.printf("%-5s %-20s %-15s %-15s%n", "Num", "Nom", "Date Début", "Date Fin");
        for (Tache t : tachesProjet) {
            System.out.printf("%-5d %-20s %-15s %-15s%n",
                    t.getId(), t.getNom(),
                    sdf.format(t.getDateDebut()),
                    sdf.format(t.getDateFin()));
        }


        System.out.println("\nProjet " + proj1.getId()
                + "  Nom : " + proj1.getNom()
                + "  Date début : " + sdf.format(proj1.getDateDebut()) + " =====");
        System.out.println("Liste des tâches:");
        System.out.printf("%-5s %-20s %-20s %-20s%n",
                "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");
        List<EmployeTache> tachesRealisees = projetService.findTachesRealisees(proj1.getId());
        for (EmployeTache et : tachesRealisees) {
            Tache t = tacheService.findById(et.getPk().getTache());
            System.out.printf("%-5d %-20s %-20s %-20s%n",
                    t.getId(),
                    t.getNom(),
                    sdf.format(et.getDateDebutReelle()),
                    sdf.format(et.getDateFinReelle()));
        }


        List<Tache> tachesPrix = tacheService.findByPrixSuperieur(1000);
        for (Tache t : tachesPrix) {
            System.out.println("Tâche : " + t.getNom() + " | Prix : " + t.getPrix() + " DH");
        }



        Date d1 = sdf.parse("01/02/2013");
        Date d2 = sdf.parse("30/03/2013");
        List<Tache> tachesDates = tacheService.findTachesEntreDeuxDates(d1, d2);
        for (Tache t : tachesDates) {
            System.out.println("Tâche : " + t.getNom() + " | Prix : " + t.getPrix() + " DH");
        }
    }
}