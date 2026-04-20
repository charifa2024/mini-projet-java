// model/Employe.java
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Employe implements IPaye {
    int id;
    String nom;
    String email;
    String departement;
    LocalDate dateEmbauche;



    public int getAnciennete() {
        return (int) ChronoUnit.YEARS.between(dateEmbauche, LocalDate.now());
    }

 

    

}