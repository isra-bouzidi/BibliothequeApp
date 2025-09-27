/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 *
 * @author Isra Bouzidi
 */



import javax.swing.*;
import java.awt.*;
import model.Utilisateur;

public class MainFrame extends JFrame {

    private UtilisateurPanel utilisateurPanel;
    private JTabbedPane tabs;

    public MainFrame() {
        setTitle("📚 Gestion de la Bibliothèque");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("Bienvenue dans l'application de gestion de bibliothèque", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 18));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(header, BorderLayout.NORTH);

        utilisateurPanel = new UtilisateurPanel();
        add(utilisateurPanel, BorderLayout.CENTER);

        utilisateurPanel.setLoginListener(utilisateur -> {
            String role = utilisateur.getRole();
            afficherInterfaceSelonRole(role);
        });
    }

    private void afficherInterfaceSelonRole(String role) {
        remove(utilisateurPanel);

        tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabs.setTabPlacement(JTabbedPane.TOP);

        switch (role.toLowerCase()) {
            case "administrateur":
                tabs.addTab("📖 Livres", new LivrePanel());
                tabs.addTab("👤 Adhérents", new AdherentPanel());
                tabs.addTab("📅 Emprunts", new EmpruntPanel());
                break;

            case "bibliothecaire":
                tabs.addTab("📅 Emprunts", new EmpruntPanel());
                break;

            default:
                JOptionPane.showMessageDialog(this, "Rôle non reconnu : " + role);
                System.exit(0);
        }

        add(tabs, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
