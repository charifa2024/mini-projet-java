import java.time.LocalDate;

public class EmployeHoraire extends Employe {
    double tauxHoraire;
    int heuresTravaillees;
    @Override
    public double calculerSalaireBrut() {
        return tauxHoraire * heuresTravaillees;
    }
    @Override
    public double calculerPrimeAnciennete() {
        int anciennete = getAnciennete();
        if (anciennete < 2) {
            return 0;
        } else if (anciennete <= 5 && anciennete >= 2) {
            return calculerSalaireBrut() * 0.05;
        } else if (anciennete > 5) {
            return calculerSalaireBrut() * 0.10;
        } else {
            return 0;
        }
    }

    public EmployeHoraire(int id, String nom, String email, String departement, LocalDate dateEmbauche, double tauxHoraire, int heuresTravaillees) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.departement = departement;
        this.dateEmbauche = dateEmbauche;
        this.tauxHoraire = tauxHoraire;

        if(heuresTravaillees < 0) {
            throw new IllegalArgumentException("Le nombre d'heures travaillées ne peut pas dépasser le plafond légal de 240 h");
        }else {
            this.heuresTravaillees = heuresTravaillees;
        }
    }


    
}
