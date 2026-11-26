import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner lecteur = new Scanner(System.in);
        int choix;
        String[] tableauTache = new String[10];
        int nbTache = 0;
        do {
            System.out.println("Veuillez sélectionner une option de navigation :");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Afficher les tâches");
            System.out.println("3. Supprimer une tâche");
            System.out.println("4. Quitter");
            choix = lecteur.nextInt();
            lecteur.nextLine();
            switch (choix) {
                case 1 -> {
                    if (nbTache == tableauTache.length) {
                        System.out.println("Tableau plein");
                    } else {
                        System.out.println("Saisissez la tâche : ");
                        tableauTache[nbTache] = lecteur.nextLine();
                        nbTache++;
                    }
                }
                case 2 -> {
                    if (nbTache == 0) {
                        System.out.println("Liste vide, veuillez saisir une tâche");
                    } else {
                        for (int i = 0; i < nbTache; i++) {
                            System.out.println(i + 1 + ". " + tableauTache[i]);
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Pour supprimer une tâche, veuillez indiquer le numéro de la tâche à supprimer");
                    int tacheASupprimer = lecteur.nextInt();
                    int indexASupprimer = tacheASupprimer - 1;
                    if (tacheASupprimer < 1 || tacheASupprimer > nbTache) {
                        System.out.println("Tâche inexistante");
                    } else {
                        for (int j = indexASupprimer; j < nbTache - 1; j++) {
                            tableauTache[j] = tableauTache[j + 1];
                        }
                        tableauTache[nbTache - 1] = null;
                        nbTache--;
                        System.out.println("Tâche supprimée : " + tacheASupprimer);
                    }
                }
                case 4 -> System.out.println("Vous quittez le programme...");
                default -> System.out.println("Choix inconnu");
            }
        } while (choix != 4);
        lecteur.close();
    }
}