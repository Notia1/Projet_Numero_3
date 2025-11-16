import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EquipementInformatique PC=new EquipementInformatique(
               "Ordinateur portable",
                "hp",
                220,
                LocalDate.of(2025,5,15),
                200,
        "Intel Core",
        64,
        128,
        "NVIDIA",
        "Windows 11");
        PC.afficherInfos();
        PC.afficherConfig();
        System.out.println("Remise :"+PC.calculerRemise()+"$");

        Electromenager congélateur= new Electromenager("Réfrigérateur",
                "Samsung",
                500,
                LocalDate.of(2020,04,20),
                30,
                "A+",
                200,
                38,
                "encastrable",
                "classe A");
        congélateur.afficherDetails();
        System.out.println("Remise :"+PC.calculerRemise()+"$");

        AccessoireElectronique clavier = new AccessoireElectronique(
                "Clavier",
                "Logitech",
                15,LocalDate.of(2016,10,13),
                2000,
                "Laptop/Desktop",
                "clavier",
                "bleu",
                0.15,
                "plastique");
        clavier.afficherInfos();
        clavier.afficherComptabilite();
        System.out.println("Remise :"+PC.calculerRemise()+"$");

    }
}
