import java.time.LocalDate;

public class AccessoireElectronique extends ProduitElectronique {
   private String comptabilite;
   private String typAccessoire;
   private String couleur;
   private double poids;
   private String materiau;

   public AccessoireElectronique(String nomProduit, String marqueProduit, double prixProduit,
                                     LocalDate dateProduit, int stock, String comptabilite,
                                     String typAccessoire, String couleur, double poids, String materiau) {
       super(nomProduit,marqueProduit,prixProduit,dateProduit,stock);
       this.comptabilite = comptabilite;
       this.typAccessoire = typAccessoire;
       this.couleur = couleur;
       this.poids = poids;
       this.materiau = materiau;
   }
   public void setComptabilite(String comptabilite) {
       this.comptabilite = comptabilite;
   }
   public void setTypAccessoire(String typAccessoire) {
       this.typAccessoire = typAccessoire;
   }
   public void setCouleur(String couleur) {
       this.couleur = couleur;
   }
   public void setPoids(double poids) {
       this.poids = poids;
   }
   public void setMateriau(String materiau) {
       this.materiau = materiau;
   }

   public String getComptabilite() {
       return this.comptabilite;
   }
   public String getTypAccessoire() {
       return this.typAccessoire;
   }
   public String getCouleur() {
       return this.couleur;
   }
   public double getPoids() {
       return this.poids;
   }
   public String getMateriau() {
       return this.materiau;
   }
   public void afficherComptabilite() {
       System.out.println("Compatibilite :"+this.comptabilite);
   }
}
