import java.util.Date;
public class Zakazy {
    private int idZakaza;
    private String sotrudnik;  
    private String klient;     
    private String tur;        
    private Date dataZakaza;
    private int kolTuristov;
    private double summa;

    public Zakazy(int idZakaza, String sotrudnik, String klient, String tur,
                  Date dataZakaza, int kolTuristov, double summa) {
        this.idZakaza = idZakaza;
        this.sotrudnik = sotrudnik;
        this.klient = klient;
        this.tur = tur;
        this.dataZakaza = dataZakaza;
        this.kolTuristov = kolTuristov;
        this.summa = summa;
    }
    public int getIdZakaza() { return idZakaza; }
    public String getSotrudnik() { return sotrudnik; }
    public String getKlient() { return klient; }
    public String getTur() { return tur; }
    public Date getDataZakaza() { return dataZakaza; }
    public int getKolTuristov() { return kolTuristov; }
    public double getSumma() { return summa; }
}
