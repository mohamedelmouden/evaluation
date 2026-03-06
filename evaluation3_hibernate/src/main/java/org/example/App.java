package org.example;

import ma.projet.beans.*;
import ma.projet.services.*;
import ma.projet.util.HibernateUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        HibernateUtil.getSessionFactory();


        HommeService hommeService = new HommeService();
        FemmeService femmeService = new FemmeService();
        MariageService mariageService = new MariageService();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        //créer 10 femmes et 5 hommes
        // 10 femmes
        Femme f1  = new Femme("SALIMA",  "RAMI",    "0611111111", "Casablanca", sdf.parse("01/01/1970"));
        Femme f2  = new Femme("KARIMA",  "ALAMI",   "0622222222", "Rabat",      sdf.parse("15/03/1968"));
        Femme f3  = new Femme("AMAL",    "ALI",     "0633333333", "Fes",        sdf.parse("20/06/1972"));
        Femme f4  = new Femme("WAFA",    "ALAOUI",  "0644444444", "Marrakech",  sdf.parse("10/09/1975"));
        Femme f5  = new Femme("NADIA",   "Hassan",  "0655555555", "Agadir",     sdf.parse("05/12/1980"));
        Femme f6  = new Femme("SARA",    "BENALI",  "0666666666", "Tanger",     sdf.parse("22/04/1985"));
        Femme f7  = new Femme("FATIMA",  "ZAHRA",   "0677777777", "Meknes",     sdf.parse("14/07/1960"));
        Femme f8  = new Femme("HOUDA",   "IDRISSI", "0688888888", "Oujda",      sdf.parse("30/11/1978"));
        Femme f9  = new Femme("LAILA",   "TAHIRI",  "0699999999", "Kenitra",    sdf.parse("08/02/1990"));
        Femme f10 = new Femme("ZINEB",   "MANSOURI","0600000000", "Tetouan",    sdf.parse("25/08/1955"));

        femmeService.create(f1);
        femmeService.create(f2);
        femmeService.create(f3);
        femmeService.create(f4);
        femmeService.create(f5);
        femmeService.create(f6);
        femmeService.create(f7);
        femmeService.create(f8);
        femmeService.create(f9);
        femmeService.create(f10);


        // 5 hommes
        Homme h1 = new Homme("SAFI",    "SAID",    "0612345678", "Casablanca", sdf.parse("01/01/1960"));
        Homme h2 = new Homme("ALAMI",   "MOHAMED", "0623456789", "Rabat",      sdf.parse("15/06/1955"));
        Homme h3 = new Homme("BENALI",  "KARIM",   "0634567890", "Fes",        sdf.parse("20/03/1965"));
        Homme h4 = new Homme("TAHIRI",  "OMAR",    "0645678901", "Meknes",     sdf.parse("10/09/1970"));
        Homme h5 = new Homme("IDRISSI", "YOUSSEF", "0656789012", "Tanger",     sdf.parse("05/12/1975"));

        hommeService.create(h1);
        hommeService.create(h2);
        hommeService.create(h3);
        hommeService.create(h4);
        hommeService.create(h5);


        // mariages 4 femmes
        mariageService.create(new Mariage(new MariagePK(h1.getId(), f1.getId()),
                sdf.parse("03/09/1990"), null, 4));
        mariageService.create(new Mariage(new MariagePK(h1.getId(), f3.getId()),
                sdf.parse("03/09/1995"), null, 2));
        mariageService.create(new Mariage(new MariagePK(h1.getId(), f4.getId()),
                sdf.parse("04/11/2000"), null, 3));

        // mariage échoué
        mariageService.create(new Mariage(new MariagePK(h1.getId(), f2.getId()),
                sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0));

        // marié à 4 femmes entre 2 dates
        mariageService.create(new Mariage(new MariagePK(h1.getId(), f5.getId()),
                sdf.parse("01/06/2005"), null, 1));

        // mariages
        mariageService.create(new Mariage(new MariagePK(h2.getId(), f6.getId()),
                sdf.parse("10/05/1985"), sdf.parse("10/05/1990"), 2));
        mariageService.create(new Mariage(new MariagePK(h2.getId(), f7.getId()),
                sdf.parse("15/08/1991"), null, 3));

        mariageService.create(new Mariage(new MariagePK(h3.getId(), f8.getId()),
                sdf.parse("20/03/2000"), null, 2));

        // femme mariée 2 fois
        mariageService.create(new Mariage(new MariagePK(h4.getId(), f9.getId()),
                sdf.parse("01/01/2010"), sdf.parse("01/01/2015"), 1));
        mariageService.create(new Mariage(new MariagePK(h5.getId(), f9.getId()),
                sdf.parse("01/06/2016"), null, 0));



// afficher la liste des femmes
        List<Femme> femmes = femmeService.findAll();
        System.out.printf("%-5s %-15s %-15s %-15s%n", "Id", "Nom", "Prénom", "Date Naissance");
        for (Femme f : femmes) {
            System.out.printf("%-5d %-15s %-15s %-15s%n",
                    f.getId(), f.getNom(), f.getPrenom(),
                    sdf.format(f.getDateNaissance()));
        }


        // afficher la femme la plus âgée
        Femme plusAgee = femmeService.findFemmePlusAgee();
        if (plusAgee != null) {
            System.out.println("Nom : " + plusAgee.getNom()
                    + " " + plusAgee.getPrenom()
                    + " | Date Naissance : " + sdf.format(plusAgee.getDateNaissance()));
        }


        //afficher les épouses d'un homme donné

        System.out.println(" epouses de " + h1.getNom() + " " + h1.getPrenom() );
        Date d1 = sdf.parse("01/01/1980");
        Date d2 = sdf.parse("01/01/2024");
        List<Femme> epouses = hommeService.findEpousesByHomme(h1.getId(), d1, d2);
        for (Femme f : epouses) {
            System.out.println("- " + f.getNom() + " " + f.getPrenom());
        }

        // nombre d'enfants d'une femme entre deux dates

        System.out.println("nombre d'enfants de " + f1.getNom() + " entre 1985 et 2024 ");
        Date d3 = sdf.parse("01/01/1985");
        Date d4 = sdf.parse("01/01/2024");
        int nbrEnfants = femmeService.nbrEnfantsByFemme(f1.getId(), d3, d4);
        System.out.println("Nombre d'enfants : " + nbrEnfants);


        // femmes mariées deux fois ou plus
        System.out.println("femmes mariées 2 fois ou plus");
        List<Femme> femmesDeuxFois = femmeService.femmesMarieesDeuxFois();
        if (femmesDeuxFois != null && !femmesDeuxFois.isEmpty()) {
            for (Femme f : femmesDeuxFois) {
                System.out.println("- " + f.getNom() + " " + f.getPrenom());
            }
        } else {
            System.out.println("aucune femme mariée deux fois.");
        }

        // hommes mariés à quatre femmes entre deux dates
        System.out.println("hommes mariés à 4 femmes entre 1980 et 2024");
        List<Homme> hommes4 = hommeService.findHommeMariesAQuatreFemmes(d1, d2);
        if (hommes4 != null && !hommes4.isEmpty()) {
            for (Homme h : hommes4) {
                System.out.println("- " + h.getNom() + " " + h.getPrenom());
            }
        } else {
            System.out.println("aucun homme marié à 4 femmes.");
        }

        // afficher les mariages d'un homme avec tous les détails
        System.out.println("détails des mariages de " + h1.getNom() + " " + h1.getPrenom());
        hommeService.afficherMariagesHomme(h1.getId());

        HibernateUtil.shutdown();

    }
}