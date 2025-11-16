import java.time.LocalDate;

public class Electromenager extends ProduitElectronique {
    private String consommationEnergie;
    private double capacite;
    private double niveauSonore;
    private String typeAppareil;
    private String classeEnegie;

    public Electromenager (String nomProduit,String marqueProduit,double prixProduit,LocalDate dateProduit,
                           int stock, String consommationEnergie, double capacite,
                           double niveauSonore, String typeAppareil, String classeEnegie) {
        super(nomProduit,marqueProduit,prixProduit,dateProduit,stock);
        this.consommationEnergie = consommationEnergie;
        this.capacite = capacite;
        this.niveauSonore = niveauSonore;
        this.typeAppareil = typeAppareil;
        this.classeEnegie = classeEnegie;

    }
    public void setConsommationEnergie(String consommationEnergie) {
        this.consommationEnergie = consommationEnergie;
    }
    public void setCapacite(double capacite) {
        this.capacite = capacite;
    }
    public void setNiveauSonore(double niveauSonore) {
        this.niveauSonore = niveauSonore;
    }
    public void setTypeAppareil(String typeAppareil) {
        this.typeAppareil = typeAppareil;
    }
    public void setClasseEnegie(String classeEnegie) {
        this.classeEnegie = classeEnegie;
    }
    public String getConsommationEnergie() {
        return this.consommationEnergie;
    }
    public double getCapacite() {
        return this.capacite;
    }
    public double getNiveauSonore() {
        return this.niveauSonore;
    }
    public String getTypeAppareil() {
        return this.typeAppareil;
    }
    public String getClasseEnegie() {
        return this.classeEnegie;
    }
    public void afficherDetails(){
        afficherInfos();
        System.out.println("consommation : "+this.consommationEnergie);
        System.out.println("capacite : "+this.capacite+"litres");
        System.out.println("niveauSonore : "+this.niveauSonore+"db");
        System.out.println("typeAppareil : "+this.typeAppareil);
        System.out.println("classeEnegie : "+this.classeEnegie);

    }
}
