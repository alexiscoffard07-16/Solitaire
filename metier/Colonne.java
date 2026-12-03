package metier;

public class Colonne
{
    private Pile pileColonne ;

    public Colonne ()
    {
        this.pileColonne = new Pile() ;
    }

    public Pile getPileColonne ()   { return this.pileColonne ; }
    public Carte getSommet ()       { return this.pileColonne.getSommet() ;}

    public Carte getCarte ( int index )
    {
        if ( index < 0 || index >= this.pileColonne.getNumCarte() )
        {
            return null ;
        }
        return this.pileColonne.getPile()[index] ;
    }

    public void empiler ( Carte c )
    {
        this.pileColonne.empiler(c) ;
    }

    public Carte depiler ()
    {
        Carte c = this.pileColonne.depiler() ;
        if ( this.pileColonne.getNumCarte() > 0 )
        {
            this.pileColonne.getSommet().setEstVisible(true) ;
        }
        return c ;
    }

    public boolean estVide ()
    {
        return this.pileColonne.estVide() ;
    }

    public boolean peutPoser(Carte c)
    {
        if (this.pileColonne.estVide())
        {
            return c.getValeur().equals("Roi");
        }

        Carte sommet = this.pileColonne.getSommet();
        boolean couleurOpposee = (sommet.estRouge() && c.estNoire()) || (sommet.estNoire() && c.estRouge());
        boolean valeurInferieure = c.valeurEnChiffre(c.getValeur()) == sommet.valeurEnChiffre(sommet.getValeur()) - 1;

        return couleurOpposee && valeurInferieure;
    }

    public void ajouterListeCartes ( Carte[] listeCartes )
    {
        for ( Carte c : listeCartes )
        {
            this.empiler(c) ;
        }
    }

    public Carte[] retirerListeCartes(int indice)
    {
        if (indice < 0 || indice >= this.pileColonne.getNumCarte() || !this.getCarte(indice).estVisible())
            return null;

        int nbCartesARetirer = this.pileColonne.getNumCarte() - indice;
        Carte[] listeCartes = new Carte[nbCartesARetirer];

        for (int i = nbCartesARetirer - 1; i >= 0; i--)
        {
            listeCartes[i] = this.depiler(); 
        }

        return listeCartes;
    }

    public Carte[] retirerPaquetCartes ( int indice )
    {
        return this.retirerListeCartes(indice) ;
    }
}