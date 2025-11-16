import java.time.LocalDate;

public class EquipementInformatique extends ProduitElectronique {
    private String processeur;
    private int memoireRam;
    private int stockage;
    private String carteGraphique;
    private String systemeExploitation;

    public EquipementInformatique(String nomProduit, String marqueProduit, double prixProduit,
                                  LocalDate dateProduit, int stock,
                                  String processeur, int memoireRam, int stockage,
                                  String carteGraphique, String systemeExploitation) {
        super(nomProduit,marqueProduit,prixProduit,dateProduit,stock);
        this.processeur = processeur;
        this.memoireRam = memoireRam;
        this.stockage = stockage;
        this.carteGraphique = carteGraphique;
        this.systemeExploitation = systemeExploitation;
    }

    public void setProcesseur(String processeur) {
        this.processeur = processeur;
    }
    public void setMemoireRam(int memoireRam) {
        this.memoireRam = memoireRam;
    }
    public void setStockage(int stockage) {
        this.stockage = stockage;
    }
    public void setCarteGraphique(String carteGraphique) {
        this.carteGraphique = carteGraphique;
    }
    public void setSystemeExploitation(String systemeExploitation) {
        this.systemeExploitation = systemeExploitation;
    }
    public String getProcesseur() {
        return this.processeur;
    }
    public int getMemoireRam() {
        return this.memoireRam;
    }
    public int getStockage() {
        return this.stockage;
    }
    public String getCarteGraphique() {
        return this.carteGraphique;
    }
    public String getSystemeExploitation() {
        return this.systemeExploitation;
    }
    public void afficherConfig(){
        System.out.println("processeur : "+this.processeur);
        System.out.println("memoireRam : "+this.memoireRam);
        System.out.println("stockage : "+this.stockage+"GO");
        System.out.println("carteGraphique : "+this.carteGraphique);
        System.out.println("systemeExploitation : "+this.systemeExploitation);
    }
}
