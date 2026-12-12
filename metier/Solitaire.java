package metier;

public class Solitaire
{
    private Pioche pioche ;
    private Pile defausse ;
    private Famille[] familles ;
    private Colonne[] colonnes ;

    public Solitaire()
    {
        this.pioche = new Pioche() ;
        this.defausse = new Pile() ;
        this.familles = new Famille[4] ;
        this.colonnes = new Colonne[7] ;

        this.initialiserJeu();
    }

    public Pioche getPioche () { return this.pioche ; }
    public Pile getDefausse () { return this.defausse ; }
    public Famille[] getFamilles () { return this.familles ; }
    public Colonne[] getColonnes () { return this.colonnes ; }

    public void creerFamilles ()
    {
        String[] couleurs = {"Coeur", "Carreau", "Pique", "Trefle"} ;
        for ( int i = 0 ; i < 4 ; i++ )
        {
            this.familles[i] = new Famille(couleurs[i]) ;
        }
    }

    public void creerColonnes ()
    {
        for ( int i = 0 ; i < 7 ; i++ )
        {
            this.colonnes[i] = new Colonne() ;
        }
    }

    public void initialiserJeu ()
    {
        this.pioche.initialiserPioche();
        this.creerFamilles() ;
        this.creerColonnes() ;
        for ( int i = 0 ; i < 7 ; i++ )
        {
            for ( int j = 0 ; j <= i ; j++ )
            {
                Carte c = this.pioche.depiler() ;
                if ( j == i ) { c.setEstVisible(true) ; }
                this.colonnes[i].empiler(c) ;
            }
        }
    }

    public void reinitialiserJeu ()
    {
        this.defausse.vider() ;
        this.initialiserJeu();
    }

    public void piocher ()
    {
        if ( this.pioche.estVide() )
        {
            while ( !this.defausse.estVide() )
            {
                Carte c = this.defausse.depiler() ;

                if (c != null)
                {
                    c.setEstVisible(false) ;
                    this.pioche.empiler(c) ;
                }
            }
        }
        else
        {
            Carte c = this.pioche.depiler() ;
            c.setEstVisible(true) ;
            this.defausse.empiler(c) ;
        }
    }

    public boolean estGagne ()
    {
        for ( Famille f : this.familles )
        {
            if ( !f.estComplete() ) { return false ; }
        }
        return true ;
    }

    public boolean defausseVersColonne ( int indiceColonne )
    {
        if (!this.estColonneValide(indiceColonne))
            return false;
        
        Carte c = this.defausse.depiler() ;

        if (c == null) return false;

        if ( this.colonnes[indiceColonne].peutPoser(c) )
        {
            this.colonnes[indiceColonne].empiler(c) ;
            return true ;
        }
        else
        {
            this.defausse.empiler(c) ;
            return false ;
        }
    }

    public boolean defausseVersFamille ( int indiceFamille )
    {
        if (!this.estFamilleValide(indiceFamille))
            return false;

        Carte c = this.defausse.depiler() ;

        if (c == null) return false;

        if ( this.familles[indiceFamille].peutPoser(c) )
        {
            this.familles[indiceFamille].empiler(c) ;
            return true ;
        }
        else
        {
            this.defausse.empiler(c) ;
            return false ;
        }
    }

    public boolean colonneVersColonne(int indColSrc, int indCarte, int indColDest)
    {
        if (!this.estColonneValide(indColSrc) || !this.estColonneValide(indColDest))
            return false;

        if (indColSrc == indColDest)
            return false;

        Carte carteBase = this.colonnes[indColSrc].getCarte(indCarte);

        if (carteBase != null && carteBase.estVisible() && this.colonnes[indColDest].peutPoser(carteBase))
        {
            Carte[] paquet = this.colonnes[indColSrc].retirerListeCartes(indCarte);
            this.colonnes[indColDest].ajouterListeCartes(paquet);
            return true;
        }
        return false;
    }

    public boolean colonneVersFamille ( int indColSrc, int indFamDest )
    {
        if (!this.estColonneValide(indColSrc) || !this.estFamilleValide(indFamDest))
            return false;
        
        Carte c = this.colonnes[indColSrc].getSommet();

        if (c != null && this.familles[indFamDest].peutPoser(c))
        {
            this.colonnes[indColSrc].depiler();
            this.familles[indFamDest].empiler(c) ;
            return true ;
        }
        else
        {
            return false ;
        }
    }

    public boolean familleVersColonne ( int indFamSrc, int indColDest )
    {
        if (!this.estFamilleValide(indFamSrc) || !this.estColonneValide(indColDest))
            return false;

        Carte c = this.familles[indFamSrc].depiler() ;

        if ( c == null ) { return false ; }

        if ( this.colonnes[indColDest].peutPoser(c) )
        {
            this.colonnes[indColDest].empiler(c) ;
            return true ;
        }
        else
        {
            this.familles[indFamSrc].empiler(c) ;
            return false ;
        }
    }

    private boolean estColonneValide(int indice)
    {
        return indice >= 0 && indice < this.colonnes.length;
    }

    private boolean estFamilleValide(int indice)
    {
        return indice >= 0 && indice < this.familles.length;
    }
}