import java.util.Date;
public class Tur {
    private int idTur;
    private String nazvanie;
    private String strana;
    private String otel;
    private Date dataVyleta;
    private int dney;
    private double cena;

    public Tur(int idTur, String nazvanie, String strana, String otel,
               Date dataVyleta, int dney, double cena) {
        this.idTur = idTur;
        this.nazvanie = nazvanie;
        this.strana = strana;
        this.otel = otel;
        this.dataVyleta = dataVyleta;
        this.dney = dney;
        this.cena = cena;
    }
    public int getIdTur() { return idTur; }
    public String getNazvanie() { return nazvanie; }
    public String getStrana() { return strana; }
    public String getOtel() { return otel; }
    public Date getDataVyleta() { return dataVyleta; }
    public int getDney() { return dney; }
    public double getCena() { return cena; }
}
