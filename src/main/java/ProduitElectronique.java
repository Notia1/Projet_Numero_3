import java.time.LocalDate;

public class ProduitElectronique {
    private String nomProduit;
    private String marqueProduit;
    private double prixProduit;
    private LocalDate dateProduit;
    private int stock;


    public ProduitElectronique (String nomProduit, String marqueProduit
            , double prixProduit, LocalDate dateProduit, int stock) {
        this.nomProduit = nomProduit;
        this.marqueProduit = marqueProduit;
        this.prixProduit = prixProduit;
        this.dateProduit = dateProduit;
        this.stock = stock;
    }
    public void setNomProduit(String nomProduit) {
      this.nomProduit = nomProduit;
    }
    public void setMarqueProduit(String marqueProduit) {
        this.marqueProduit = marqueProduit;
    }
    public void setPrixProduit(double prixProduit) {
        this.prixProduit = prixProduit;
    }
    public void setDateProduit(LocalDate dateProduit) {
        this.dateProduit = dateProduit;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public String getNomProduit() {
        return this.nomProduit;
    }
    public String getMarqueProduit() {
        return this.marqueProduit;
    }
    public double getPrixProduit() {
        return this.prixProduit;
    }
    public LocalDate getDateProduit() {
        return this.dateProduit;
    }
    public int getStock() {
        return this.stock;
    }
    public void afficherInfos(){
        System.out.println("Nom produit: " + this.nomProduit);
        System.out.println("Marque produit: " + this.marqueProduit);
        System.out.println("Prix produit: " + this.prixProduit+"$");
        System.out.println("Date produit: " + this.dateProduit);
        System.out.println("Stock: " + this.stock);
    }
    public double calculerRemise(){
        return this.prixProduit*0.1;//pour 10% de remise
    }
}
