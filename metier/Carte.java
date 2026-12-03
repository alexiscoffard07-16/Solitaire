package metier;

public class Carte 
{
    private String couleur ;
    private String valeur  ;
    private boolean estVisible ;

    public Carte ( String couleur , String valeur, boolean estVisible )
    {
        this.couleur = couleur ;
        this.valeur  = valeur  ;
        this.estVisible = estVisible ;
    }

    public Carte ( Carte c  )
    {
        this.couleur = c.getCouleur() ;
        this.valeur  = c.getValeur()  ;
        this.estVisible = c.estVisible() ;
    }
    
    public String getCouleur     () { return this.couleur ; }
    public String getValeur      () { return this.valeur  ; }
    public boolean estVisible () { return this.estVisible ; }

    public void   setCouleur ( String couleur ) { this.couleur = couleur ; }
    public void   setValeur  ( String valeur  ) { this.valeur  = valeur  ; }
    public void   setEstVisible ( boolean estVisible ) { this.estVisible = estVisible ; }

    public boolean estRouge ()
    {
        return ( this.couleur.equals("Coeur") || this.couleur.equals("Carreau") ) ;
    }

    public boolean estNoire ()
    {
        return ( this.couleur.equals("Pique") || this.couleur.equals("Trefle") ) ;
    }

    public void inverserVisibilite ()
    {
        this.estVisible = !this.estVisible ;
    }

    public int valeurEnChiffre(String valeur)
    {
        int valeurChiffre = 0 ;
        
        switch ( valeur )
        {
            case "As"   : valeurChiffre = 1  ; break ;
            case "2"    : valeurChiffre = 2  ; break ;
            case "3"    : valeurChiffre = 3  ; break ;
            case "4"    : valeurChiffre = 4  ; break ;
            case "5"    : valeurChiffre = 5  ; break ;
            case "6"    : valeurChiffre = 6  ; break ;
            case "7"    : valeurChiffre = 7  ; break ;
            case "8"    : valeurChiffre = 8  ; break ;
            case "9"    : valeurChiffre = 9  ; break ;
            case "10"   : valeurChiffre = 10 ; break ;
            case "Valet": valeurChiffre = 11 ; break ;
            case "Reine": valeurChiffre = 12 ; break ;
            case "Roi"  : valeurChiffre = 13 ; break ;
        }

        return valeurChiffre ;
    }

    public String toString ()
    {
        return this.valeur + " de " + this.couleur ;
    }
}
