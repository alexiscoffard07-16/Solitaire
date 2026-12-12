package ihm;

import controleur.Controleur;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import metier.*;

public class PanelJeu extends JPanel implements ActionListener
{
    private static final int LARGEUR_CARTE    = 140;
    private static final int HAUTEUR_CARTE    = 196;
    private static final int ESPACE_COLONNES  = 30;
    private static final int Y_RANGEE_HAUTE   = 25;
    private static final int Y_COLONNES       = Y_RANGEE_HAUTE + HAUTEUR_CARTE + 40;
    private static final int DECALAGE_CACHEE  = 18;
    private static final int DECALAGE_VISIBLE = 34;

    private static final int AUCUNE_SELECTION = 0;
    private static final int SOURCE_DEFAUSSE  = 1;
    private static final int SOURCE_FAMILLE   = 2;
    private static final int SOURCE_COLONNE   = 3;

    private Controleur ctrl;
    private FrameJeu   frame;
    private int        indice;

    private JButton   btnAccueil;
    private JButton   btnNouvellePartie;
    private JLabel    lblMessage;
    private PanelTapis panelTapis;

    // État de la sélection courante (clic-clic)
    private int typeSelection   = AUCUNE_SELECTION;
    private int indexPileSource = -1;
    private int indexCarteSource = -1;

    public PanelJeu(Controleur ctrl, FrameJeu frame, int indice)
    {
        this.setLayout(new BorderLayout());
        this.setBackground(ConstantesIHM.COULEUR_FOND);

        this.ctrl   = ctrl;
        this.frame  = frame;
        this.indice = indice;

        this.creerComposants();
        this.positionnerComposants();
        this.activerComposants();

        this.setVisible(true);
    }

    /*-------------------------------*/
    /*   Création et placement IHM   */
    /*-------------------------------*/

    private void creerComposants()
    {
        this.btnAccueil        = new JButton("Accueil");
        this.btnNouvellePartie = new JButton("Nouvelle partie");
        this.lblMessage        = new JLabel("Cliquez sur la pioche ou sélectionnez une carte.");

        this.styliserBouton(this.btnAccueil);
        this.styliserBouton(this.btnNouvellePartie);

        this.lblMessage.setFont(new Font("Sans-Serif", Font.BOLD, 16));
        this.lblMessage.setForeground(Color.WHITE);

        this.panelTapis = new PanelTapis();
    }

    private void styliserBouton(JButton btn)
    {
        btn.setFont(new Font("Sans-Serif", Font.BOLD, 15));
        btn.setBackground(ConstantesIHM.COULEUR_FOND_BOUTON_ACCUEIL);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            ConstantesIHM.RELIEF,
            BorderFactory.createEmptyBorder(6, 16, 6, 16)
        ));
    }

    private void positionnerComposants()
    {
        JPanel barreHaut = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        barreHaut.setBackground(new Color(14, 95, 14));
        barreHaut.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ConstantesIHM.COULEUR_FOND_BOUTON_ACCUEIL));

        barreHaut.add(this.btnAccueil);
        barreHaut.add(this.btnNouvellePartie);
        barreHaut.add(Box.createHorizontalStrut(20));
        barreHaut.add(this.lblMessage);

        this.add(barreHaut, BorderLayout.NORTH);
        this.add(this.panelTapis, BorderLayout.CENTER);
    }

    private void activerComposants()
    {
        this.btnAccueil.addActionListener(this);
        this.btnNouvellePartie.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == this.btnAccueil)
        {
            this.annulerSelection();
            this.frame.setPnl(this.frame.getPnl(0));
        }
        else if (e.getSource() == this.btnNouvellePartie)
        {
            this.ctrl.reinitialiserJeu();
            this.annulerSelection();
            this.lblMessage.setText("Nouvelle partie lancée !");
            this.panelTapis.repaint();
        }
    }

    private void annulerSelection()
    {
        this.typeSelection    = AUCUNE_SELECTION;
        this.indexPileSource  = -1;
        this.indexCarteSource = -1;
    }

    private void verifierVictoire()
    {
        if (this.ctrl.estGagne())
        {
            this.panelTapis.repaint();
            int choix = JOptionPane.showConfirmDialog(
                this,
                "Félicitations, vous avez gagné ! Voulez-vous rejouer ?",
                "Victoire !",
                JOptionPane.YES_NO_OPTION
            );
            if (choix == JOptionPane.YES_OPTION)
            {
                this.ctrl.reinitialiserJeu();
                this.annulerSelection();
                this.lblMessage.setText("Nouvelle partie lancée !");
                this.panelTapis.repaint();
            }
        }
    }

    /*-------------------------------*/
    /*   Panneau interne du tapis    */
    /*-------------------------------*/

    private class PanelTapis extends JPanel
    {
        public PanelTapis()
        {
            this.setBackground(ConstantesIHM.COULEUR_FOND);

            this.addMouseListener(new MouseAdapter()
            {
                @Override
                public void mousePressed(MouseEvent e)
                {
                    gererClic(e.getX(), e.getY());
                }
            });
        }

        private int getXColonne(int col)
        {
            int largeurTotale = 7 * LARGEUR_CARTE + 6 * ESPACE_COLONNES;
            int margeGauche   = Math.max(20, (this.getWidth() - largeurTotale) / 2);
            return margeGauche + col * (LARGEUR_CARTE + ESPACE_COLONNES);
        }

        private int getEspacementVertical(Colonne colonne, boolean estVisible)
        {
            int nbCartes = colonne.getPileColonne().getNumCarte();
            int espaceDispo = this.getHeight() - Y_COLONNES - HAUTEUR_CARTE - 20;

            if (nbCartes > 12 && espaceDispo > 100)
            {
                return estVisible ? Math.max(22, espaceDispo / nbCartes) : 12;
            }
            return estVisible ? DECALAGE_VISIBLE : DECALAGE_CACHEE;
        }

        private void gererClic(int x, int y)
        {
            // 1. Clic dans la rangée du haut (Pioche, Défausse, Familles)
            if (y >= Y_RANGEE_HAUTE && y <= Y_RANGEE_HAUTE + HAUTEUR_CARTE)
            {
                // Pioche (alignée sur la colonne 0)
                int xPioche = this.getXColonne(0);
                if (x >= xPioche && x <= xPioche + LARGEUR_CARTE)
                {
                    ctrl.piocher();
                    annulerSelection();
                    lblMessage.setText("Pioche effectuée.");
                    this.repaint();
                    return;
                }

                // Défausse (alignée sur la colonne 1)
                int xDefausse = this.getXColonne(1);
                if (x >= xDefausse && x <= xDefausse + LARGEUR_CARTE)
                {
                    if (typeSelection == SOURCE_DEFAUSSE)
                    {
                        annulerSelection();
                        lblMessage.setText("Sélection annulée.");
                    }
                    else if (!ctrl.getDefausse().estVide())
                    {
                        typeSelection   = SOURCE_DEFAUSSE;
                        indexPileSource = -1;
                        indexCarteSource = -1;
                        lblMessage.setText("Défausse sélectionnée : " + ctrl.getDefausse().getSommet());
                    }
                    this.repaint();
                    return;
                }

                // Les 4 Familles (alignées sur les colonnes 3 à 6)
                for (int f = 0; f < 4; f++)
                {
                    int xFamille = this.getXColonne(3 + f);
                    if (x >= xFamille && x <= xFamille + LARGEUR_CARTE)
                    {
                        traiterClicFamille(f);
                        this.repaint();
                        return;
                    }
                }
            }

            // 2. Clic dans la zone des 7 colonnes
            if (y >= Y_COLONNES)
            {
                for (int c = 0; c < 7; c++)
                {
                    int xCol = this.getXColonne(c);
                    if (x >= xCol && x <= xCol + LARGEUR_CARTE)
                    {
                        traiterClicColonne(c, y);
                        this.repaint();
                        return;
                    }
                }
            }

            // 3. Clic dans le vide
            annulerSelection();
            this.repaint();
        }

        private void traiterClicFamille(int indexFamille)
        {
            if (typeSelection == AUCUNE_SELECTION)
            {
                if (!ctrl.getFamilles()[indexFamille].estVide())
                {
                    typeSelection    = SOURCE_FAMILLE;
                    indexPileSource  = indexFamille;
                    indexCarteSource = -1;
                    lblMessage.setText("Famille sélectionnée : " + ctrl.getFamilles()[indexFamille].getSommet());
                }
                return;
            }

            boolean coupValide = false;

            if (typeSelection == SOURCE_DEFAUSSE)
            {
                coupValide = ctrl.defausseVersFamille(indexFamille);
            }
            else if (typeSelection == SOURCE_COLONNE)
            {
                Colonne colSrc = ctrl.getColonnes()[indexPileSource];
                // On ne peut monter vers une famille que la carte du sommet de la colonne
                if (indexCarteSource == colSrc.getPileColonne().getNumCarte() - 1)
                {
                    coupValide = ctrl.colonneVersFamille(indexPileSource, indexFamille);
                }
            }

            annulerSelection();
            lblMessage.setText(coupValide ? "Carte montée dans la famille !" : "Impossible de poser cette carte ici.");
            if (coupValide) verifierVictoire();
        }

        private void traiterClicColonne(int indexColonne, int mouseY)
        {
            Colonne col      = ctrl.getColonnes()[indexColonne];
            int     nbCartes = col.getPileColonne().getNumCarte();

            // Déterminer quelle carte précise a été cliquée (en partant du sommet vers le bas)
            int carteCliquee = -1;
            if (nbCartes > 0)
            {
                int[] positionsY = new int[nbCartes];
                int   yCourant   = Y_COLONNES;
                for (int j = 0; j < nbCartes; j++)
                {
                    positionsY[j] = yCourant;
                    yCourant += this.getEspacementVertical(col, col.getCarte(j).estVisible());
                }

                for (int j = nbCartes - 1; j >= 0; j--)
                {
                    if (mouseY >= positionsY[j] && mouseY <= positionsY[j] + HAUTEUR_CARTE)
                    {
                        carteCliquee = j;
                        break;
                    }
                }
            }

            // Cas 1 : aucune sélection en cours -> on sélectionne la carte cliquée si elle est visible
            if (typeSelection == AUCUNE_SELECTION)
            {
                if (carteCliquee >= 0 && col.getCarte(carteCliquee).estVisible())
                {
                    typeSelection    = SOURCE_COLONNE;
                    indexPileSource  = indexColonne;
                    indexCarteSource = carteCliquee;
                    lblMessage.setText("Sélection : " + col.getCarte(carteCliquee));
                }
                return;
            }

            // Cas 2 : une sélection est déjà active -> on tente le déplacement
            if (typeSelection == SOURCE_COLONNE && indexPileSource == indexColonne)
            {
                // Si on reclique sur une autre carte visible de la même colonne, on change la sélection
                if (carteCliquee >= 0 && carteCliquee != indexCarteSource && col.getCarte(carteCliquee).estVisible())
                {
                    indexCarteSource = carteCliquee;
                    lblMessage.setText("Sélection : " + col.getCarte(carteCliquee));
                }
                else
                {
                    annulerSelection();
                    lblMessage.setText("Sélection annulée.");
                }
                return;
            }

            boolean coupValide = false;

            if (typeSelection == SOURCE_DEFAUSSE)
            {
                coupValide = ctrl.defausseVersColonne(indexColonne);
            }
            else if (typeSelection == SOURCE_FAMILLE)
            {
                coupValide = ctrl.familleVersColonne(indexPileSource, indexColonne);
            }
            else if (typeSelection == SOURCE_COLONNE)
            {
                coupValide = ctrl.colonneVersColonne(indexPileSource, indexCarteSource, indexColonne);
            }

            annulerSelection();
            lblMessage.setText(coupValide ? "Déplacement effectué." : "Déplacement interdit.");
            if (coupValide) verifierVictoire();
        }

        /*-------------------------------*/
        /*      Rendu graphique 2D       */
        /*-------------------------------*/

        @Override
        protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // 1. Dessin de la Pioche (colonne 0, haut)
            int xPioche = this.getXColonne(0);
            if (!ctrl.getPioche().estVide())
            {
                this.dessinerDosCarte(g2, xPioche, Y_RANGEE_HAUTE);
            }
            else
            {
                this.dessinerEmplacementVide(g2, xPioche, Y_RANGEE_HAUTE, "Pioche");
            }

            // 2. Dessin de la Défausse (colonne 1, haut)
            int xDefausse = this.getXColonne(1);
            Carte sommetDefausse = ctrl.getDefausse().getSommet();
            if (sommetDefausse != null)
            {
                this.dessinerCarteVisible(g2, sommetDefausse, xDefausse, Y_RANGEE_HAUTE);
                if (typeSelection == SOURCE_DEFAUSSE)
                {
                    this.dessinerContourSelection(g2, xDefausse, Y_RANGEE_HAUTE, HAUTEUR_CARTE);
                }
            }
            else
            {
                this.dessinerEmplacementVide(g2, xDefausse, Y_RANGEE_HAUTE, "Défausse");
            }

            // 3. Dessin des 4 Familles (colonnes 3 à 6, haut)
            Famille[] familles = ctrl.getFamilles();
            for (int f = 0; f < 4; f++)
            {
                int   xFam   = this.getXColonne(3 + f);
                Carte sommet = familles[f].getSommet();
                if (sommet != null)
                {
                    this.dessinerCarteVisible(g2, sommet, xFam, Y_RANGEE_HAUTE);
                    if (typeSelection == SOURCE_FAMILLE && indexPileSource == f)
                    {
                        this.dessinerContourSelection(g2, xFam, Y_RANGEE_HAUTE, HAUTEUR_CARTE);
                    }
                }
                else
                {
                    this.dessinerEmplacementVide(g2, xFam, Y_RANGEE_HAUTE, familles[f].getCouleurFamille());
                }
            }

            // 4. Dessin des 7 Colonnes
            Colonne[] colonnes = ctrl.getColonnes();
            for (int c = 0; c < 7; c++)
            {
                int xCol     = this.getXColonne(c);
                int nbCartes = colonnes[c].getPileColonne().getNumCarte();

                if (nbCartes == 0)
                {
                    this.dessinerEmplacementVide(g2, xCol, Y_COLONNES, "Roi");
                    continue;
                }

                int yCourant      = Y_COLONNES;
                int yDebutSelect  = -1;
                int yFinSelect    = -1;

                for (int j = 0; j < nbCartes; j++)
                {
                    Carte carte = colonnes[c].getCarte(j);
                    if (carte.estVisible())
                    {
                        this.dessinerCarteVisible(g2, carte, xCol, yCourant);
                    }
                    else
                    {
                        this.dessinerDosCarte(g2, xCol, yCourant);
                    }

                    if (typeSelection == SOURCE_COLONNE && indexPileSource == c && j == indexCarteSource)
                    {
                        yDebutSelect = yCourant;
                    }
                    if (typeSelection == SOURCE_COLONNE && indexPileSource == c && j >= indexCarteSource)
                    {
                        yFinSelect = yCourant + HAUTEUR_CARTE;
                    }

                    yCourant += this.getEspacementVertical(colonnes[c], carte.estVisible());
                }

                if (yDebutSelect != -1)
                {
                    this.dessinerContourSelection(g2, xCol, yDebutSelect, yFinSelect - yDebutSelect);
                }
            }
        }

        private void dessinerEmplacementVide(Graphics2D g2, int x, int y, String libelle)
        {
            g2.setColor(new Color(255, 255, 255, 40));
            g2.fillRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, 12, 12);

            g2.setColor(new Color(255, 255, 255, 130));
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, 12, 12);

            g2.setFont(new Font("Sans-Serif", Font.BOLD, 15));
            FontMetrics fm = g2.getFontMetrics();
            int texteX = x + (LARGEUR_CARTE - fm.stringWidth(libelle)) / 2;
            int texteY = y + (HAUTEUR_CARTE + fm.getAscent()) / 2 - 4;
            g2.drawString(libelle, texteX, texteY);
        }

        private void dessinerDosCarte(Graphics2D g2, int x, int y)
        {
            // Grille exacte 15x24 du motif pixel art :
            // '.' = transparent, 'R' = rouge bordure, 'B' = rouge cadre,
            // 'F' = rouge fond, 'M' = bordeaux arcs, 'O' = or central, 'W' = reflet blanc
            String[] motif = {
                ".RRRRRRRRRRRRR.",
                "RBBBBBBBBBBBBBR",
                "RBFFFFFFFFFFFBR",
                "RBFFFMMMMMFFFBR",
                "RBFFMMMMMMMFFBR",
                "RBFMMMMMMMMMFBR",
                "RBFFMMMFMMMFFBR",
                "RBFMFFFFFFFMFBR",
                "RBFFFFFFFFFFFBR",
                "RBFFFFFOFFFFFBR",
                "RBFFFFOOWFFFFBR",
                "RBFFFOOOOOFFFBR",
                "RBFFFOOOOOFFFBR",
                "RBFFFFFOFFFFFBR",
                "RBFFFFOOOFFFFBR",
                "RBFFFFFFFFFFFBR",
                "RBFMFFFFFFFMFBR",
                "RBFFMMMFMMMFFBR",
                "RBFMMMMMMMMMFBR",
                "RBFFMMMMMMMFFBR",
                "RBFFFMMMMMFFFBR",
                "RBFFFFFFFFFFFBR",
                "RBBBBBBBBBBBBBR",
                ".RRRRRRRRRRRRR."
            };

            Color rougeBordure = new Color(228, 12,  12);
            Color rougeCadre   = new Color(214, 24,  24);
            Color rougeFond    = new Color(198, 26,  26);
            Color bordeauxArc  = new Color(142, 36,  36);
            Color orPique      = new Color(235, 185, 15);

            int nbLignes   = motif.length;       // 24
            int nbColonnes = motif[0].length();    // 15

            for (int lig = 0; lig < nbLignes; lig++)
            {
                for (int col = 0; col < nbColonnes; col++)
                {
                    char pixel = motif[lig].charAt(col);
                    if (pixel == '.') continue;

                    switch (pixel)
                    {
                        case 'R' : g2.setColor(rougeBordure); break;
                        case 'B' : g2.setColor(rougeCadre);   break;
                        case 'F' : g2.setColor(rougeFond);    break;
                        case 'M' : g2.setColor(bordeauxArc);  break;
                        case 'O' : g2.setColor(orPique);      break;
                        case 'W' : g2.setColor(Color.WHITE);  break;
                    }

                    // Calcul arrondi des bornes pour éviter toute micro-fissure entre deux pixels
                    int px1 = x + (int) Math.round(col       * LARGEUR_CARTE / (double) nbColonnes);
                    int py1 = y + (int) Math.round(lig       * HAUTEUR_CARTE / (double) nbLignes);
                    int px2 = x + (int) Math.round((col + 1) * LARGEUR_CARTE / (double) nbColonnes);
                    int py2 = y + (int) Math.round((lig + 1) * HAUTEUR_CARTE / (double) nbLignes);

                    g2.fillRect(px1, py1, px2 - px1, py2 - py1);
                }
            }
        }

        private void dessinerCarteVisible(Graphics2D g2, Carte c, int x, int y)
        {
            // Dessin de secours lisible tant que les 52 PNG ne sont pas tous exportés
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, 12, 12);

            g2.setColor(Color.DARK_GRAY);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, 12, 12);

            g2.setColor(c.estRouge() ? new Color(210, 25, 25) : Color.BLACK);
            g2.setFont(new Font("Sans-Serif", Font.BOLD, 18));

            String symbole   = getSymboleCouleur(c.getCouleur());
            String texteHaut = getValeurCourte(c.getValeur()) + " " + symbole;
            g2.drawString(texteHaut, x + 10, y + 24);

            g2.setFont(new Font("Sans-Serif", Font.PLAIN, 48));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(symbole, x + (LARGEUR_CARTE - fm.stringWidth(symbole)) / 2, y + HAUTEUR_CARTE / 2 + 16);
        }

        private void dessinerContourSelection(Graphics2D g2, int x, int y, int hauteur)
        {
            g2.setColor(ConstantesIHM.COULEUR_INDICE_ACTIVE);
            g2.setStroke(new BasicStroke(3.5f));
            g2.drawRoundRect(x - 2, y - 2, LARGEUR_CARTE + 4, hauteur + 4, 14, 14);
        }

        private String getSymboleCouleur(String couleur)
        {
            switch (couleur)
            {
                case "Coeur"   : return "♥";
                case "Carreau" : return "♦";
                case "Pique"   : return "♠";
                case "Trefle"  : return "♣";
                default        : return "?";
            }
        }

        private String getValeurCourte(String valeur)
        {
            switch (valeur)
            {
                case "Valet" : return "V";
                case "Reine" : return "Q";
                case "Roi"   : return "K";
                default      : return valeur;
            }
        }
    }
}