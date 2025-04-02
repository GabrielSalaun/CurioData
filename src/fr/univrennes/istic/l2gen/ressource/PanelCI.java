package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

public class PanelCI {
    
    private JFrame frame;

    private String nom;
    private String region;
    private String departement;
    private String dommainethematique;
    private String ville;
    private String adresse;
    private String dateCreation;
    private String categorie;
    private String histoire;
    private String theme;
    private String protectionBatiment;
    private String siteWeb;
    private String coordonnees;

    private JPanel elementsCI;
    private JButton quit;


    public PanelCI(JFrame f){
        frame = f;
        frame.setSize(1380, 720);
        initialisation();
    }

    public void initialisation(){

        elementsCI = new JPanel();
        elementsCI.setBounds(1080, 0, 300, 720);
        elementsCI.setBackground(new Color(107, 114, 142));

        quit = new JButton("Quitter");

        elementsCI.add(quit);
        frame.add(elementsCI, BorderLayout.EAST);

        frame.revalidate();
        frame.repaint();
        addActionListenerCI();
    }

    public void addActionListenerCI(){
        quit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                frame.remove(elementsCI);
                frame.setSize(1080, 720);
                
            }
            
        });
    }


}
