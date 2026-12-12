package controleur;

import ihm.FrameJeu;
import java.awt.Dimension;
import metier.*;

public class Controleur
{
    private Solitaire metier;
    private FrameJeu  frameJeu;
    private Dimension tailleEcran;

    int hJeu, lJeu;

    public Controleur()
    {
        this.metier   = new Solitaire();
        this.frameJeu = new FrameJeu(this);

        this.tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        this.hJeu = (int) this.tailleEcran.getHeight();
        this.lJeu = (int) this.tailleEcran.getWidth();

        this.frameJeu.setSize(this.tailleEcran);
    }

    /*-------------------------------*/
    /*      Accesseurs pour l'IHM    */
    /*-------------------------------*/

    public Pioche    getPioche()   { return this.metier.getPioche();   }
    public Pile      getDefausse() { return this.metier.getDefausse(); }
    public Famille[] getFamilles() { return this.metier.getFamilles(); }
    public Colonne[] getColonnes() { return this.metier.getColonnes(); }

    /*-------------------------------*/
    /*        Actions de jeu         */
    /*-------------------------------*/

    public void piocher()
    {
        this.metier.piocher();
    }

    public boolean defausseVersColonne(int indexColonne)
    {
        return this.metier.defausseVersColonne(indexColonne);
    }

    public boolean defausseVersFamille(int indexFamille)
    {
        return this.metier.defausseVersFamille(indexFamille);
    }

    public boolean colonneVersColonne(int indColSrc, int indCarte, int indColDest)
    {
        return this.metier.colonneVersColonne(indColSrc, indCarte, indColDest);
    }

    public boolean colonneVersFamille(int indColSrc, int indFamDest)
    {
        return this.metier.colonneVersFamille(indColSrc, indFamDest);
    }

    public boolean familleVersColonne(int indFamSrc, int indColDest)
    {
        return this.metier.familleVersColonne(indFamSrc, indColDest);
    }

    public boolean estGagne()
    {
        return this.metier.estGagne();
    }

    public void reinitialiserJeu()
    {
        this.metier.reinitialiserJeu();
    }

    public static void main(String[] args)
    {
        new Controleur();
    }
}