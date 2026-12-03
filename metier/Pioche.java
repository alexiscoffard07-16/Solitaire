package metier;

public class Pioche 
{
    private Carte[] tabPioche ;
    private int     cptPioche ;

    public Pioche()
    {
        this.tabPioche      = new Carte[52] ;
        this.cptPioche = 0             ;

        this.initialiserPioche();
    }

    public Carte[] getPioche (                ) { return this.tabPioche   ; }
    public void    setPioche ( Carte[] pioche ) { this.tabPioche = pioche ; }

    public void  empiler ( Carte c) 
    {
        this.tabPioche[cptPioche] = c ;
        this.cptPioche++ ;
    }
    public Carte depiler () 
    {
        if ( this.cptPioche == 0 ) { return null ; }

        Carte c = this.tabPioche[--cptPioche] ;
        this.tabPioche[cptPioche] = null ;

        return c ;
    }

    public boolean estVide () 
    {   
        boolean estVide = this.cptPioche == 0 ;
        
        if ( estVide ) { return true ; }
        return false ;
    }

    public void creerPioche ()
    {
        String[] tabCoul = {"Coeur", "Carreau", "Pique", "Trefle"} ;

        String[] tabVal  = { "As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Valet", "Reine", "Roi"} ;

        for ( String coul : tabCoul )
        {
            for ( String val : tabVal )
            {
                this.empiler(new Carte(coul, val, false));
            }
        }
    }

    public void melanger () 
    {
        for ( int cpt = 0 ; cpt < this.tabPioche.length - 1 ; cpt++ )
        {
            int   rnd = (int)   ( Math.random() * 52 ) ;
            Carte tmp = new Carte ( this.tabPioche[rnd] ) ;

            this.tabPioche[rnd] = this.tabPioche[cpt] ;
            this.tabPioche[cpt] = tmp ;
        }
    }

    public void initialiserPioche () 
    {
        this.cptPioche = 0 ;
        this.creerPioche();
        this.melanger   ();
    }
}
