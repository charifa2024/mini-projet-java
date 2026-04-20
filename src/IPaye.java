public interface IPaye {
    public double calculerSalaireBrut();
    public double calculerPrimeAnciennete();

    default double calculerCharges(double taux) {
        return (calculerSalaireBrut() + calculerPrimeAnciennete()) * taux;
    }

    default double calculerCharges() {
        return calculerCharges(0.20);
    }

    default double calculerNetAPayer() {
        return (calculerSalaireBrut() + calculerPrimeAnciennete()) - calculerCharges();
    }
}