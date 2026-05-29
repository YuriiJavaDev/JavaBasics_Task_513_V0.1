package com.yurii.pavlenko.app;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;

/**
 * Custom frame architecture demonstrating centralized UI properties synchronization via AbstractAction.
 */
public class ActionProperties extends JFrame {

    /**
     * Entry point.
     */
    public static void main(String[] args) {
        // Enforce thread-safe Swing execution context mapping on the EDT
        SwingUtilities.invokeLater(() -> {
            ActionProperties app = new ActionProperties();
            app.setVisible(true);
        });
    }

    /**
     * Constructs the application layout and binds components to the metadata action model.
     */
    public ActionProperties() {
        super("Action Properties Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        // Instantiate the centralized single source of truth action
        SaveAction saveAction = new SaveAction();

        // Assemble the system application top menu structures
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        // Populate the JMenuItem with the action metadata container
        JMenuItem saveMenuItem = new JMenuItem(saveAction);
        fileMenu.add(saveMenuItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        // Configure the container layout and populate the JButton with the same action container
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 40));
        JButton saveButton = new JButton(saveAction);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));

        controlPanel.add(saveButton);
        add(controlPanel, BorderLayout.CENTER);
    }

    /**
     * Centralized action class encapsulating behavioral definitions and visual metadata properties.
     */
    private static class SaveAction extends AbstractAction {

        /**
         * Populates the internal value hash map with required component configuration data keys.
         */
        public SaveAction() {
            // Set the visual text string attribute
            putValue(Action.NAME, "Save");

            // Set the hover tooltip string attribute
            putValue(Action.SHORT_DESCRIPTION, "Save file");

            // Set a programmatic clean vector square icon to simulate a disk image
            putValue(Action.SMALL_ICON, new Icon() {
                @Override
                public void paintIcon(Component c, Graphics g, int x, int y) {
                    g.setColor(Color.BLUE);
                    g.fillRect(x, y, 16, 16);
                    g.setColor(Color.WHITE);
                    g.fillRect(x + 3, y + 3, 10, 5);
                }

                @Override
                public int getIconWidth() {
                    return 16;
                }

                @Override
                public int getIconHeight() {
                    return 16;
                }
            });
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // Standard action feedback verification routing
            System.out.println("File saving initiated...");
        }
    }
}
