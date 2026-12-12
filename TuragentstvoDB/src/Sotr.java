import java.util.Date;

public class Sotr {
    private int idSotr;
    private String fam;
    private String name;
    private String otchestvo;
    private Date dateBirth;
    private String doljnost; 

    public Sotr(int idSotr, String fam, String name, String otchestvo,
                Date dateBirth, String doljnost) {
        this.idSotr = idSotr;
        this.fam = fam;
        this.name = name;
        this.otchestvo = otchestvo;
        this.dateBirth = dateBirth;
        this.doljnost = doljnost;
    }
    public int getIdSotr() { return idSotr; }
    public String getFam() { return fam; }
    public String getName() { return name; }
    public String getOtchestvo() { return otchestvo; }
    public Date getDateBirth() { return dateBirth; }
    public String getDoljnost() { return doljnost; }
}
