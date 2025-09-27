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
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import dao.EmpruntDAO;
import model.Emprunt;

public class EmpruntPanel extends JPanel {

    private EmpruntDAO empruntDAO; 
    private JTable table;
    private DefaultTableModel tableModel;

    public EmpruntPanel() {
        empruntDAO = new EmpruntDAO();

        setLayout(new BorderLayout());

        JLabel lblTitre = new JLabel("📅 Gestion des Emprunts", SwingConstants.CENTER);
        lblTitre.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(lblTitre, BorderLayout.NORTH);
        tableModel = new DefaultTableModel(new Object[]{"ID", "ID Livre", "ID Adhérent", "Date Emprunt", "Date Retour"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnCharger = new JButton("🔄 Charger Emprunt");
        JButton btnAjouter = new JButton("➕ Ajouter Emprunt");
        JButton btnModifier = new JButton("✏ Modifier Emprunt");
        JButton btnSupprimer = new JButton("🗑 Supprimer Emprunt");

        buttonPanel.add(btnCharger);
        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);

        add(buttonPanel, BorderLayout.SOUTH);

        btnCharger.addActionListener(e -> chargerEmprunts());

        btnAjouter.addActionListener(e -> ajouterEmprunt());

        btnModifier.addActionListener(e -> modifierEmprunt());

        btnSupprimer.addActionListener(e -> supprimerEmprunt());

        chargerEmprunts();
    }

    private void chargerEmprunts() {
        List<Emprunt> emprunts = empruntDAO.listerEmprunts();
        tableModel.setRowCount(0);

        for (Emprunt e : emprunts) {
            tableModel.addRow(new Object[]{
                    e.getId(),
                    e.getLivreId(),
                    e.getAdherentId(),
                    e.getDateEmprunt(),
                    e.getDateRetour() != null ? e.getDateRetour() : ""
            });
        }
    }

    private void ajouterEmprunt() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));

        JTextField livreIdField = new JTextField();
        JTextField adherentIdField = new JTextField();
        JTextField dateEmpruntField = new JTextField();
        JTextField dateRetourField = new JTextField();

        panel.add(new JLabel("ID Livre :"));
        panel.add(livreIdField);
        panel.add(new JLabel("ID Adhérent :"));
        panel.add(adherentIdField);
        panel.add(new JLabel("Date Emprunt (YYYY-MM-DD) :"));
        panel.add(dateEmpruntField);
        panel.add(new JLabel("Date Retour (optionnelle, YYYY-MM-DD) :"));
        panel.add(dateRetourField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Ajouter Emprunt", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                int livreId = Integer.parseInt(livreIdField.getText().trim());
                int adherentId = Integer.parseInt(adherentIdField.getText().trim());
                LocalDate dateEmprunt = LocalDate.parse(dateEmpruntField.getText().trim());
                String dateRetourText = dateRetourField.getText().trim();
                LocalDate dateRetour = dateRetourText.isEmpty() ? null : LocalDate.parse(dateRetourText);

                Emprunt emprunt = new Emprunt(0, livreId, adherentId, dateEmprunt, dateRetour);
                empruntDAO.ajouterEmprunt(emprunt);
                chargerEmprunts();
                JOptionPane.showMessageDialog(this, "Emprunt ajouté avec succès !");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Les IDs doivent être des nombres entiers.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Les dates doivent être au format YYYY-MM-DD.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void modifierEmprunt() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un emprunt à modifier.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        int currentLivreId = (int) tableModel.getValueAt(selectedRow, 1);
        int currentAdherentId = (int) tableModel.getValueAt(selectedRow, 2);
        String currentDateEmprunt = tableModel.getValueAt(selectedRow, 3).toString();
        String currentDateRetour = tableModel.getValueAt(selectedRow, 4).toString();

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));

        JTextField livreIdField = new JTextField(String.valueOf(currentLivreId));
        JTextField adherentIdField = new JTextField(String.valueOf(currentAdherentId));
        JTextField dateEmpruntField = new JTextField(currentDateEmprunt);
        JTextField dateRetourField = new JTextField(currentDateRetour);

        panel.add(new JLabel("ID Livre :"));
        panel.add(livreIdField);
        panel.add(new JLabel("ID Adhérent :"));
        panel.add(adherentIdField);
        panel.add(new JLabel("Date Emprunt (YYYY-MM-DD) :"));
        panel.add(dateEmpruntField);
        panel.add(new JLabel("Date Retour (optionnelle, YYYY-MM-DD) :"));
        panel.add(dateRetourField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Modifier Emprunt", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                int newLivreId = Integer.parseInt(livreIdField.getText().trim());
                int newAdherentId = Integer.parseInt(adherentIdField.getText().trim());
                LocalDate newDateEmprunt = LocalDate.parse(dateEmpruntField.getText().trim());
                String dateRetourText = dateRetourField.getText().trim();
                LocalDate newDateRetour = dateRetourText.isEmpty() ? null : LocalDate.parse(dateRetourText);

                Emprunt emprunt = new Emprunt(id, newLivreId, newAdherentId, newDateEmprunt, newDateRetour);
                empruntDAO.modifierEmprunt(emprunt);
                chargerEmprunts();
                JOptionPane.showMessageDialog(this, "Emprunt modifié avec succès !");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Les IDs doivent être des nombres entiers.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Les dates doivent être au format YYYY-MM-DD.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors de la modification : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void supprimerEmprunt() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un emprunt à supprimer.");
            return;
        }

        int id = (int) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Confirmez-vous la suppression de l'emprunt sélectionné ?", "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                empruntDAO.supprimerEmprunt(id);
                chargerEmprunts();
                JOptionPane.showMessageDialog(this, "Emprunt supprimé avec succès !");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
