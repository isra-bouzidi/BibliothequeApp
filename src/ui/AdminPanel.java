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

public class AdminPanel extends JPanel {
    public AdminPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(new JLabel("Interface Administrateur"));

        add(new LivrePanel());
        add(new AdherentPanel());
        add(new EmpruntPanel());
    }
}

