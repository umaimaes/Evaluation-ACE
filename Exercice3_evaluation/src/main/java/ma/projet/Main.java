package ma.projet;

import ma.projet.classes.*;
import ma.projet.service.*;
import ma.projet.util.HibernateConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupérer les services
        HommeService hommeService = context.getBean(HommeService.class);
        FemmeService femmeService = context.getBean(FemmeService.class);
        MarriageService MarriageService = context.getBean(MarriageService.class);

        try {
            // Nettoyer les données existantes
            nettoyerDonnees(MarriageService, hommeService, femmeService);

            // Création de 5 hommes
            Homme h1 = new Homme("SAFI", "SAID", LocalDate.of(1960, 5, 15));
            Homme h2 = new Homme("ALAMI", "MOHAMED", LocalDate.of(1965, 8, 20));
            Homme h3 = new Homme("BENNANI", "AHMED", LocalDate.of(1970, 3, 10));
            Homme h4 = new Homme("CHRAIBI", "HASSAN", LocalDate.of(1975, 11, 5));
            Homme h5 = new Homme("DAOUD", "KARIM", LocalDate.of(1980, 7, 25));

            hommeService.create(h1);
            hommeService.create(h2);
            hommeService.create(h3);
            hommeService.create(h4);
            hommeService.create(h5);
            System.out.println("✓ 5 hommes créés");

            // Création de 10 femmes
            Femme f1 = new Femme("SALINA", "BAMI", LocalDate.of(1965, 2, 12));
            Femme f2 = new Femme("AMAL", "ALI", LocalDate.of(1970, 6, 18));
            Femme f3 = new Femme("MAHA", "ALLAOUI", LocalDate.of(1968, 9, 22));
            Femme f4 = new Femme("KARIMA", "ALAMI", LocalDate.of(1972, 4, 8));
            Femme f5 = new Femme("FATIMA", "BENNANI", LocalDate.of(1975, 12, 3));
            Femme f6 = new Femme("NADIA", "CHRAIBI", LocalDate.of(1978, 7, 15));
            Femme f7 = new Femme("SOUAD", "DAOUD", LocalDate.of(1980, 1, 28));
            Femme f8 = new Femme("LATIFA", "ELAMI", LocalDate.of(1982, 10, 11));
            Femme f9 = new Femme("HANAE", "FARES", LocalDate.of(1985, 3, 7));
            Femme f10 = new Femme("SANA", "GHARBI", LocalDate.of(1988, 8, 19));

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
            System.out.println("✓ 10 femmes créées");

            // Création des Marriages
            // SAFI SAID a 4 Marriages (3 en cours, 1 échoué)
            Marriage m1 = new Marriage(LocalDate.of(1990, 9, 8), h1, f1);
            m1.setNombreEnfants(4);

            Marriage m2 = new Marriage(LocalDate.of(1995, 9, 8), h1, f2);
            m2.setNombreEnfants(2);

            Marriage m3 = new Marriage(LocalDate.of(2000, 11, 4), h1, f3);
            m3.setNombreEnfants(3);

            Marriage m4 = new Marriage(LocalDate.of(1989, 9, 8), LocalDate.of(1990, 9, 3), 0, h1, f4);

            // ALAMI MOHAMED a 2 Marriages
            Marriage m5 = new Marriage(LocalDate.of(1992, 5, 10), h2, f5);
            m5.setNombreEnfants(2);

            Marriage m6 = new Marriage(LocalDate.of(2005, 7, 15), h2, f6);
            m6.setNombreEnfants(1);

            // BENNANI AHMED a 4 Marriages
            Marriage m7 = new Marriage(LocalDate.of(1995, 3, 20), h3, f7);
            m7.setNombreEnfants(3);

            Marriage m8 = new Marriage(LocalDate.of(2000, 8, 12), h3, f8);
            m8.setNombreEnfants(2);

            Marriage m9 = new Marriage(LocalDate.of(2005, 11, 30), h3, f9);
            m9.setNombreEnfants(1);

            Marriage m10 = new Marriage(LocalDate.of(2010, 6, 18), h3, f10);
            m10.setNombreEnfants(0);

            // CHRAIBI HASSAN a 1 Marriage
            Marriage m11 = new Marriage(LocalDate.of(2008, 4, 22), h4, f1);
            m11.setNombreEnfants(2);

            // DAOUD KARIM a 1 Marriage
            Marriage m12 = new Marriage(LocalDate.of(2012, 9, 14), h5, f2);
            m12.setNombreEnfants(1);

            MarriageService.create(m1);
            MarriageService.create(m2);
            MarriageService.create(m3);
            MarriageService.create(m4);
            MarriageService.create(m5);
            MarriageService.create(m6);
            MarriageService.create(m7);
            MarriageService.create(m8);
            MarriageService.create(m9);
            MarriageService.create(m10);
            MarriageService.create(m11);
            MarriageService.create(m12);
            System.out.println("✓ Marriages créés");

            // Tests des fonctionnalités
            System.out.println("\n=== TESTS DES FONCTIONNALITÉS ===");

            // 1. Afficher la liste des femmes
            System.out.println("\n--- Liste des femmes ---");
            List<Femme> femmes = femmeService.findAll();
            for (Femme femme : femmes) {
                System.out.printf("- %s (Née le: %s)%n", femme, femme.getDateNaissance());
            }

            // 2. Afficher la femme la plus âgée
            System.out.println("\n--- Femme la plus âgée ---");
            Femme femmePlusAgee = femmeService.findFemmeLaPlusAgee();
            if (femmePlusAgee != null) {
                System.out.printf("%s (Née le: %s)%n", femmePlusAgee, femmePlusAgee.getDateNaissance());
            }

            // 3. Afficher les épouses d'un homme donné
            System.out.println("\n--- Épouses de SAFI SAID entre 1990 et 2000 ---");
            List<Femme> epouses = hommeService.getEpousesByHommeBetweenDates(
                    h1.getId(), LocalDate.of(1990, 1, 1), LocalDate.of(2000, 12, 31));
            for (Femme epouse : epouses) {
                System.out.printf("- %s%n", epouse);
            }

            // 4. Afficher le nombre d'enfants d'une femme entre deux dates
            System.out.println("\n--- Nombre d'enfants de SALINA BAMI entre 1990-2000 ---");
            long nbEnfants = femmeService.getNombreEnfantsBetweenDates(
                    f1.getId(), LocalDate.of(1990, 1, 1), LocalDate.of(2000, 12, 31));
            System.out.printf("Nombre d'enfants: %d%n", nbEnfants);

            // 5. Afficher les femmes mariées deux fois ou plus
            System.out.println("\n--- Femmes mariées au moins deux fois ---");
            femmeService.afficherFemmesMarieesPlusieursFois();

            // 6. Afficher les hommes mariés à quatre femmes entre deux dates
            System.out.println("\n--- Hommes mariés à au moins 4 femmes entre 1990-2010 ---");
            long nbHommes = hommeService.countHommesMariesQuatreFemmesBetweenDates(
                    LocalDate.of(1990, 1, 1), LocalDate.of(2010, 12, 31));
            System.out.printf("Nombre d'hommes mariés à au moins 4 femmes: %d%n", nbHommes);

            // 7. Afficher les Marriages d'un homme avec tous les détails
            System.out.println("\n--- Détails des Marriages de SAFI SAID ---");
            hommeService.afficherMariagesHomme(h1.getId());

            System.out.println("\n✅ Application de gestion de l'état civil exécutée avec succès !");

        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
            e.printStackTrace();
        } finally {
            context.close();
        }
    }

    private static void nettoyerDonnees(MarriageService ms, HommeService hs, FemmeService fs) {
        List<Marriage> Marriages = ms.findAll();
        for (Marriage m : Marriages) {
            ms.delete(m);
        }

        List<Homme> hommes = hs.findAll();
        for (Homme h : hommes) {
            hs.delete(h);
        }

        List<Femme> femmes = fs.findAll();
        for (Femme f : femmes) {
            fs.delete(f);
        }
    }
}