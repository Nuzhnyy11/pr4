
public class Clients {
    private int idClient;
    private String fam;
    private String name;
    private String otchestvo;
    private String telefon;
    private String dogovor;

    public Clients(int idClient, String fam, String name, String otchestvo,
                   String telefon, String dogovor) {
        this.idClient = idClient;
        this.fam = fam;
        this.name = name;
        this.otchestvo = otchestvo;
        this.telefon = telefon;
        this.dogovor = dogovor;
    }

    public int getIdClient() { return idClient; }
    public String getFam() { return fam; }
    public String getName() { return name; }
    public String getOtchestvo() { return otchestvo; }
    public String getTelefon() { return telefon; }
    public String getDogovor() { return dogovor; }
}
