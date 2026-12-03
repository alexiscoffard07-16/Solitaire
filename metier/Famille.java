package metier;

public class Famille
{
    private String couleurFamille ;
    private Pile   pileFamille   ;

    public Famille ( String couleurFamille )
    {
        this.couleurFamille = couleurFamille ;
        this.pileFamille   = new Pile() ;
    }

    public String getCouleurFamille ()  { return this.couleurFamille ; }
    public Pile   getPileFamille   ()   { return this.pileFamille    ; }
    public Carte getSommet ()           { return this.pileFamille.getSommet() ; }

    public void empiler ( Carte c )
    {
        this.pileFamille.empiler(c) ;
    }

    public Carte depiler ()
    {
        return this.pileFamille.depiler() ;
    }

    public boolean estVide ()
    {
        return this.pileFamille.estVide() ;
    }

    public boolean estComplete ()
    {
        return ( this.pileFamille.getSommet() != null && this.pileFamille.getSommet().getValeur().equals("Roi") ) ;
    }

    public boolean peutPoser( Carte c )
    {
        if ( this.pileFamille.estVide() )
        {
            if ( c.getValeur().equals("As") && c.getCouleur().equals(this.couleurFamille) )
            {
                return true ;
            }
        }
        else
        {
            Carte sommet = this.pileFamille.getSommet() ;
            if ( sommet.getCouleur().equals(c.getCouleur()) )
            {
                int valeurSommet = sommet.valeurEnChiffre(sommet.getValeur()) ;
                int valeurCarte  = c.valeurEnChiffre(c.getValeur()) ;

                if ( valeurCarte == valeurSommet + 1 )
                {
                    return true ;
                }
            }
        }
        return false ;
    }
}