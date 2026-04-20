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


    
}
