/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 *
 * @author Isra Bouzidi
 */


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Isra Bouzidi
 */


import dao.LivreDAO;
import model.Livre;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LivrePanel extends JPanel {

    private final LivreDAO livreDAO = new LivreDAO();
    private final JTable table;
    private final DefaultTableModel tableModel;

    public LivrePanel() {
        setLayout(new BorderLayout());

        
        JLabel lblTitre = new JLabel("📚 Gestion des Livres", SwingConstants.CENTER);
        lblTitre.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(lblTitre, BorderLayout.NORTH);

        
        tableModel = new DefaultTableModel(new Object[]{"ID", "Titre", "Auteur", "Année", "Disponible"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

       
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnCharger = new JButton("🔄 Charger Livres");
        JButton btnAjouter = new JButton("➕ Ajouter Livre");
        JButton btnModifier = new JButton("✏️ Modifier Livre");
        JButton btnSupprimer = new JButton("🗑️ Supprimer Livre");

        btnPanel.add(btnCharger);
        btnPanel.add(btnAjouter);
        btnPanel.add(btnModifier);
        btnPanel.add(btnSupprimer);
        add(btnPanel, BorderLayout.SOUTH);

        
        btnCharger.addActionListener(e -> chargerLivres());
        btnAjouter.addActionListener(e -> afficherFormulaireAjout());
        btnModifier.addActionListener(e -> afficherFormulaireModification());
        btnSupprimer.addActionListener(e -> supprimerLivre());

        
        chargerLivres();
    }

    private void chargerLivres() {
        List<Livre> livres = livreDAO.listerLivres();
        tableModel.setRowCount(0);
        for (Livre l : livres) {
            tableModel.addRow(new Object[]{
                l.getId(),
                l.getTitre(),
                l.getAuteur(),
                l.getAnnee(),
                l.isDisponible() ? "Oui" : "Non"
            });
        }
    }

    private void afficherFormulaireAjout() {
        JTextField titreField = new JTextField();
        JTextField auteurField = new JTextField();
        JTextField anneeField = new JTextField();
        JCheckBox disponibleCheck = new JCheckBox("Disponible", true);

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Titre :"));
        panel.add(titreField);
        panel.add(new JLabel("Auteur :"));
        panel.add(auteurField);
        panel.add(new JLabel("Année :"));
        panel.add(anneeField);
        panel.add(disponibleCheck);

        int result = JOptionPane.showConfirmDialog(this, panel, "Ajouter un Livre", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String titre = titreField.getText().trim();
                String auteur = auteurField.getText().trim();
                int annee = Integer.parseInt(anneeField.getText().trim());
                boolean disponible = disponibleCheck.isSelected();

                Livre livre = new Livre(titre, auteur, annee, disponible);
                livreDAO.ajouterLivre(livre);
                chargerLivres();
                JOptionPane.showMessageDialog(this, "Livre ajouté avec succès !");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Année invalide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void afficherFormulaireModification() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un livre à modifier.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        String titre = (String) tableModel.getValueAt(selectedRow, 1);
        String auteur = (String) tableModel.getValueAt(selectedRow, 2);
        int annee = (int) tableModel.getValueAt(selectedRow, 3);
        boolean disponible = tableModel.getValueAt(selectedRow, 4).equals("Oui");

        JTextField titreField = new JTextField(titre);
        JTextField auteurField = new JTextField(auteur);
        JTextField anneeField = new JTextField(String.valueOf(annee));
        JCheckBox disponibleCheck = new JCheckBox("Disponible", disponible);

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Titre :"));
        panel.add(titreField);
        panel.add(new JLabel("Auteur :"));
        panel.add(auteurField);
        panel.add(new JLabel("Année :"));
        panel.add(anneeField);
        panel.add(disponibleCheck);

        int result = JOptionPane.showConfirmDialog(this, panel, "Modifier Livre", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String newTitre = titreField.getText().trim();
                String newAuteur = auteurField.getText().trim();
                int newAnnee = Integer.parseInt(anneeField.getText().trim());
                boolean newDisponible = disponibleCheck.isSelected();

                Livre livre = new Livre(id, newTitre, newAuteur, newAnnee, newDisponible);
                livreDAO.modifierLivre(livre);
                chargerLivres();
                JOptionPane.showMessageDialog(this, "Livre modifié avec succès !");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Année invalide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void supprimerLivre() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un livre à supprimer.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Confirmer la suppression du livre ?", "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            livreDAO.supprimerLivre(id);
            chargerLivres();
            JOptionPane.showMessageDialog(this, "Livre supprimé avec succès !");
        }
    }
}
