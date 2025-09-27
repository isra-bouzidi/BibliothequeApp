/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Isra Bouzidi
 */



import ui.AdherentPanel;
import ui.LivrePanel;
import ui.EmpruntPanel;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Définir un look and feel natif du système
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("⚠️ Impossible de définir le look and feel : " + e.getMessage());
            }

            // Création de la fenêtre principale
            JFrame frame = new JFrame("📚 Gestionnaire de Bibliothèque");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setLocationRelativeTo(null); // Centrer la fenêtre

            // Barre de menu
            JMenuBar menuBar = new JMenuBar();
            JMenu menu = new JMenu("Navigation");
            JMenuItem adherentItem = new JMenuItem("Adhérents");
            JMenuItem livreItem = new JMenuItem("Livres");
            JMenuItem empruntItem = new JMenuItem("Emprunts");

            menu.add(adherentItem);
            menu.add(livreItem);
            menu.add(empruntItem);
            menuBar.add(menu);
            frame.setJMenuBar(menuBar);

            // Conteneur central avec CardLayout pour basculer facilement entre panneaux
            JPanel contentPanel = new JPanel(new CardLayout());

            // Instanciation des panneaux
            AdherentPanel adherentPanel = new AdherentPanel();
            LivrePanel livrePanel = new LivrePanel();
            EmpruntPanel empruntPanel = new EmpruntPanel();

            // Ajouter les panneaux au contentPanel avec un identifiant
            contentPanel.add(adherentPanel, "ADHERENTS");
            contentPanel.add(livrePanel, "LIVRES");
            contentPanel.add(empruntPanel, "EMPRUNTS");

            frame.add(contentPanel, BorderLayout.CENTER);

            // Affichage initial : panneau adhérents
            CardLayout cl = (CardLayout) (contentPanel.getLayout());
            cl.show(contentPanel, "ADHERENTS");

            // Action listeners pour le menu afin de changer de panneau
            adherentItem.addActionListener(e -> cl.show(contentPanel, "ADHERENTS"));
            livreItem.addActionListener(e -> cl.show(contentPanel, "LIVRES"));
            empruntItem.addActionListener(e -> cl.show(contentPanel, "EMPRUNTS"));

            frame.setVisible(true);
        });
    }
}
