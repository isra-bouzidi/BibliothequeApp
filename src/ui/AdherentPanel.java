/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 *
 * @author Isra Bouzidi
 */


import dao.AdherentDAO;
import model.Adherent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AdherentPanel extends JPanel {

    private final AdherentDAO adherentDAO = new AdherentDAO();
    private final JTable table;
    private final DefaultTableModel tableModel;

    public AdherentPanel() {
        setLayout(new BorderLayout());

        JLabel lblTitre = new JLabel("👥 Gestion des Adhérents", SwingConstants.CENTER);
        lblTitre.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(lblTitre, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Nom", "Prénom", "Date Inscription"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnCharger = new JButton("🔄 Charger Adhérents");
        JButton btnAjouter = new JButton("➕ Ajouter Adhérent");
        JButton btnModifier = new JButton("✏️ Modifier Adhérent");
        JButton btnSupprimer = new JButton("🗑️ Supprimer Adhérent");

        btnPanel.add(btnCharger);
        btnPanel.add(btnAjouter);
        btnPanel.add(btnModifier);
        btnPanel.add(btnSupprimer);
        add(btnPanel, BorderLayout.SOUTH);

        btnCharger.addActionListener(e -> chargerAdherents());
        btnAjouter.addActionListener(e -> afficherFormulaireAjout());
        btnModifier.addActionListener(e -> afficherFormulaireModification());
        btnSupprimer.addActionListener(e -> supprimerAdherent());

        chargerAdherents();
    }

    private void chargerAdherents() {
        List<Adherent> adherents = adherentDAO.listerAdherents();
        tableModel.setRowCount(0);
        for (Adherent a : adherents) {
            tableModel.addRow(new Object[]{
                a.getId(),
                a.getNom(),
                a.getPrenom(),
                a.getDateInscription().toString()
            });
        }
    }

    private void afficherFormulaireAjout() {
        JTextField nomField = new JTextField();
        JTextField prenomField = new JTextField();
        JTextField dateInscriptionField = new JTextField(LocalDate.now().toString());

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Nom :"));
        panel.add(nomField);
        panel.add(new JLabel("Prénom :"));
        panel.add(prenomField);
        panel.add(new JLabel("Date d'inscription (YYYY-MM-DD) :"));
        panel.add(dateInscriptionField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Ajouter un Adhérent", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String nom = nomField.getText().trim();
                String prenom = prenomField.getText().trim();
                LocalDate dateInscription = LocalDate.parse(dateInscriptionField.getText().trim());

                Adherent adherent = new Adherent(0, nom, prenom, dateInscription);
                adherentDAO.ajouterAdherent(adherent);
                chargerAdherents();
                JOptionPane.showMessageDialog(this, "Adhérent ajouté avec succès !");
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Format de date invalide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void afficherFormulaireModification() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un adhérent à modifier.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        String nom = (String) tableModel.getValueAt(selectedRow, 1);
        String prenom = (String) tableModel.getValueAt(selectedRow, 2);
        String dateStr = (String) tableModel.getValueAt(selectedRow, 3);

        JTextField nomField = new JTextField(nom);
        JTextField prenomField = new JTextField(prenom);
        JTextField dateInscriptionField = new JTextField(dateStr);

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Nom :"));
        panel.add(nomField);
        panel.add(new JLabel("Prénom :"));
        panel.add(prenomField);
        panel.add(new JLabel("Date d'inscription (YYYY-MM-DD) :"));
        panel.add(dateInscriptionField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Modifier Adhérent", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String newNom = nomField.getText().trim();
                String newPrenom = prenomField.getText().trim();
                LocalDate newDate = LocalDate.parse(dateInscriptionField.getText().trim());

                Adherent adherent = new Adherent(id, newNom, newPrenom, newDate);
                adherentDAO.modifierAdherent(adherent);
                chargerAdherents();
                JOptionPane.showMessageDialog(this, "Adhérent modifié avec succès !");
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Format de date invalide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void supprimerAdherent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un adhérent à supprimer.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Confirmer la suppression de l'adhérent ?", "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            adherentDAO.supprimerAdherent(id);
            chargerAdherents();
            JOptionPane.showMessageDialog(this, "Adhérent supprimé avec succès !");
        }
    }
}
