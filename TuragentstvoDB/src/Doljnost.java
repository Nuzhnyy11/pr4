
public class Doljnost {
    private int idDoljn;
    private String name;
    private String objazannosty;
    private double oklad;
    public Doljnost(int idDoljn, String name, String objazannosty, double oklad) {
        this.idDoljn = idDoljn;
        this.name = name;
        this.objazannosty = objazannosty;
        this.oklad = oklad;
    }
    public int getIdDoljn() { return idDoljn; }
    public String getName() { return name; }
    public String getObjazannosty() { return objazannosty; }
    public double getOklad() { return oklad; }
}
