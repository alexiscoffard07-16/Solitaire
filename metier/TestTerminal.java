package metier;

public class TestTerminal
{
    public static void afficherPlateau(Solitaire solitaire)
    {
        System.out.println("\n==========================================");
        Carte sommetDefausse = solitaire.getDefausse().getSommet();
        System.out.println("Pioche   : " + (solitaire.getPioche().estVide() ? "[Vide]" : "[Cartes disponibles]"));
        System.out.println("Défausse : " + (sommetDefausse == null ? "[Vide]" : sommetDefausse));

        System.out.println("\n--- FAMILLES ---");
        for (int i = 0; i < solitaire.getFamilles().length; i++)
        {
            Famille f = solitaire.getFamilles()[i];
            Carte sommet = f.getSommet();
            System.out.println("  [" + i + "] " + f.getCouleurFamille() + " : " + (sommet == null ? "[Vide]" : sommet));
        }

        System.out.println("\n--- COLONNES ---");
        for (int i = 0; i < solitaire.getColonnes().length; i++)
        {
            Colonne col = solitaire.getColonnes()[i];
            System.out.print("  Colonne " + i + " : ");
            int nbCartes = col.getPileColonne().getNumCarte();

            if (nbCartes == 0)
                System.out.print("[Vide]");

            for (int j = 0; j < nbCartes; j++)
            {
                Carte c = col.getCarte(j);
                if (c.estVisible())
                    System.out.print("[" + j + "] " + c + "  ");
                else
                    System.out.print("[???]  ");
            }
            System.out.println();
        }
        System.out.println("==========================================");
    }

    public static void main(String[] args) 
    {
        Solitaire jeu = new Solitaire();
        String[] couleurs = {"Coeur", "Carreau", "Pique", "Trefle"};
        String[] valeurs  = {"As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Valet", "Reine", "Roi"};

        for (int i = 0; i < 4; i++)
        {
            System.out.println("Avant famille " + couleurs[i] + " complète : " + jeu.estGagne()); // false attendu
            for (String v : valeurs)
            {
                jeu.getFamilles()[i].empiler(new Carte(couleurs[i], v, true));
            }
        }
        System.out.println("Après les 4 Rois posés : " + jeu.estGagne()); // true attendu
        
        /*Solitaire solitaire = new Solitaire();

        System.out.println("Bienvenue dans le Solitaire ! Vous pouvez maintenant entrer des commandes pour interagir avec le jeu.");
        
        Scanner scanner = new Scanner(System.in);
        while (true)
        {
            afficherPlateau(solitaire);
            System.out.println("Entrez une commande : \n[1] : piocher, \n[2] : defausseVersColonne, \n[3] : defausseVersFamille, \n[4] : colonneVersColonne, \n[5] : colonneVersFamille, \n[6] : familleVersColonne) ou 'q' pour quitter le jeu.");
            String commande = scanner.nextLine();
            if (commande.equals("q"))
                break;

            switch (commande)
            {
                case "1":
                    solitaire.piocher();
                    System.out.println("Vous avez pioché une carte.");
                    break;
                
                case "2":
                    System.out.print("Entrez l'index de la colonne (0-6) : ");
                    int indexColonne = scanner.nextInt();
                    scanner.nextLine(); // Consommer le saut de ligne
                    boolean resultatColonne = solitaire.defausseVersColonne(indexColonne);
                    System.out.println("Résultat : " + resultatColonne);
                    break;

                case "3":
                    System.out.print("Entrez l'index de la famille (0-3) : ");
                    int indexFamille = scanner.nextInt();
                    scanner.nextLine(); // Consommer le saut de ligne
                    boolean resultatFamille = solitaire.defausseVersFamille(indexFamille);
                    System.out.println("Résultat : " + resultatFamille);
                    break;

                case "4":
                    System.out.print("Entrez l'index de la colonne source (0-6) : ");
                    int indColSrc = scanner.nextInt();
                    System.out.print("Entrez l'index de la carte dans la colonne source : ");
                    int indCarte = scanner.nextInt();
                    System.out.print("Entrez l'index de la colonne destination (0-6) : ");
                    int indColDest = scanner.nextInt();
                    scanner.nextLine(); // Consommer le saut de ligne
                    boolean resultatColVersCol = solitaire.colonneVersColonne(indColSrc, indCarte, indColDest);
                    System.out.println("Résultat : " + resultatColVersCol);
                    break;

                case "5":
                    System.out.print("Entrez l'index de la colonne source (0-6) : ");
                    int indColSrcFam = scanner.nextInt();
                    System.out.print("Entrez l'index de la famille destination (0-3) : ");
                    int indFamDest = scanner.nextInt();
                    scanner.nextLine(); // Consommer le saut de ligne
                    boolean resultatColVersFam = solitaire.colonneVersFamille(indColSrcFam, indFamDest);
                    System.out.println("Résultat : " + resultatColVersFam);
                    break;

                case "6":
                    System.out.print("Entrez l'index de la famille source (0-3) : ");
                    int indFamSrc = scanner.nextInt();
                    System.out.print("Entrez l'index de la colonne destination (0-6) : ");
                    int indColDestFam = scanner.nextInt();
                    scanner.nextLine(); // Consommer le saut de ligne
                    boolean resultatFamVersCol = solitaire.familleVersColonne(indFamSrc, indColDestFam);
                    System.out.println("Résultat : " + resultatFamVersCol);
                    break;
                
                default:
                    System.out.println("Commande inconnue. Veuillez réessayer.");
                    break;
            }

            if (solitaire.estGagne())
            {
                System.out.println("Félicitations ! Vous avez gagné le jeu !");
                break;
            }
        }*/
    }
}