package metier;

//import controleur.Controleur;
import java.util.Arrays;

public class Pile
{
    /*-------------------------------*/
    /*           Attributs           */
    /*-------------------------------*/

    /** Capacité maximale de la pile d'historique */
    private static final int TAILLE_MAX = 52;

    /** Tableau circulaire mémorisant les commandes textuelles jouées */
    private Carte[]   pile;

    /** Indice du prochain emplacement libre au sommet de la pile */
    private int        numCarte;

    /*-------------------------------*/
    /*         Constructeur          */
    /*-------------------------------*/

    public Pile()
    {
        this.pile      = new Carte[TAILLE_MAX];
        this.numCarte = 0;
    }

    /*-------------------------------*/
    /*            Getters            */
    /*-------------------------------*/

    public Carte getSommet()
    {
        if (this.numCarte == 0) return null;
        return this.pile[this.numCarte - 1];
    }

    public int getNumCarte()
    {
        return this.numCarte;
    }

    public Carte[] getPile()
    {
        return this.pile;
    }

    /*-------------------------------*/
    /*            Setter             */
    /*-------------------------------*/

    /*public void setPlateau(Plateau plateau)
    {
        this.plateau = plateau;
    }*/

    /*-------------------------------*/
    /*      Méthodes utilitaires     */
    /*-------------------------------*/

    public void empiler(Carte c)
    {
        this.pile[this.numCarte] = c;
        this.numCarte++;
    }

    public Carte depiler()
    {
        if (this.numCarte > 0)
        {
            this.numCarte--;
            Carte c = this.pile[this.numCarte];
            this.pile[this.numCarte] = null;
            return c;
        }
        return null;
    }

    public boolean estVide()
    {
        return this.numCarte == 0;
    }

    public void vider()
    {
        Arrays.fill(this.pile, null);
        this.numCarte = 0;
    }
}