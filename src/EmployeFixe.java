import java.time.LocalDate;

public class EmployeFixe extends Employe {
    double primePerformance ;
    double salaireBase;

    @Override
    public double calculerSalaireBrut() {
        return salaireBase + primePerformance;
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

    public EmployeFixe(int id, String nom, String email, String departement, LocalDate dateEmbauche, double primePerformance, double salaireBase) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.departement = departement;
        this.dateEmbauche = dateEmbauche;
        this.primePerformance = primePerformance;
        if (salaireBase < 3000) {
            throw new IllegalArgumentException("Le salaire de base ne peut pas être inférieur au SMIG = 3000 dh .");
        }else {
            this.salaireBase = salaireBase;
        }
    }
     
}