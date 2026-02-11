package net.ista2025.bac2IFI;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        boolean quitter = false;
        String choix;
        Scanner sc = new Scanner(System.in);

        while (!quitter) {
            System.out.println("\u001B[33m======== MENU PRINCIPAL ========\u001B[0m");
            System.out.println("1. Ajouter un opérateur");
            System.out.println("2. Enregistrer une production");
            System.out.println("3. Générer un rapport");
            System.out.println("4. Fonctionnalités supplémentaires");
            System.out.println("5. Quitter");
            System.out.print("Choix : ");

            choix = sc.nextLine();

            switch (choix) {
                case "1":
                    ecritureOperator.ecrireOperateurs(sc);
                    pause();
                    break;
                case "2":
                    ecritureProduction.ecritureProductions(sc);
                    pause();
                    break;
                case "3":
                    fichierRapport.fichierRapports();
                    pause();
                    break;
                case "4":
                    Extras.faireExtras(sc);
                    pause();
                    break;
                case "5":
                    System.out.println("======== À bientôt ! ========");
                    quitter = true;
                    break;
                default:
                    System.out.println("❌ Choix invalide, réessayez.");
                    pause();
            }
        }
    }

    private static void pause() {
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
    }
}
