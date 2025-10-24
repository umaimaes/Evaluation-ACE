package ma.projet.classes;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "femme")
@NamedQueries({
        @NamedQuery(
                name = "Femme.findFemmesMarieesAuMoinsDeuxFois",
                query = "SELECT f FROM Femme f WHERE SIZE(f.mariages) >= 2"
        )
})
// SUPPRIMEZ la NamedNativeQuery problématique
public class Femme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;
    private String prenom;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @OneToMany(mappedBy = "femme")
    private List<Marriage> marriages;

    public Femme() {}

    public Femme(String nom, String prenom, LocalDate dateNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    public List<Marriage> getMariages() { return marriages; }
    public void setMariages(List<Marriage> mariages) { this.marriages = mariages; }

    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}