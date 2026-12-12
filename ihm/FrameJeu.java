package ihm;

import controleur.Controleur;
import java.awt.*;
import javax.swing.*;

public class FrameJeu extends JFrame
{
    private Controleur ctrl;
    private JPanel     panelActif;
    private JPanel[]   tabPanel;

    public FrameJeu(Controleur ctrl)
    {
        this.ctrl = ctrl;
        this.setTitle("Solitaire");
        this.setSize(1280, 800);
        this.setLayout(new BorderLayout());

        ImageIcon icone = new ImageIcon("./images/logos/Solitaire.png");
        this.setIconImage(icone.getImage());

        this.tabPanel    = new JPanel[2];
        this.tabPanel[0] = new PanelAccueil(ctrl, this, 0);

        this.panelActif = this.tabPanel[0];
        this.add(this.panelActif, BorderLayout.CENTER);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setVisible(true);
    }

    /*-------------------------------*/
    /*            Getters            */
    /*-------------------------------*/

    public JPanel getPnl(int indice)
    {
        return this.tabPanel[indice];
    }

    /*-------------------------------*/
    /*            Setters            */
    /*-------------------------------*/

    public void setPnl(JPanel pnl)
    {
        this.remove(this.panelActif);
        this.panelActif = pnl;
        this.add(this.panelActif, BorderLayout.CENTER);

        this.revalidate();
        this.repaint();
    }

    /*-------------------------------*/
    /*      Méthodes utilitaires     */
    /*-------------------------------*/

    public void creerPanelJeu()
    {
        this.tabPanel[1] = new PanelJeu(this.ctrl, this, 1);
    }

    public Image creerImages(String chemin, int longueur, int largeur)
    {
        ImageIcon imgOriginale      = new ImageIcon(chemin);
        Image     imgRedimensionnee = imgOriginale.getImage().getScaledInstance(longueur, largeur, Image.SCALE_SMOOTH);
        return imgRedimensionnee;
    }
}