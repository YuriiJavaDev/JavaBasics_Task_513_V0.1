# Component Event Interaction: Action Properties Management (JavaBasics_Task_513_V0.1)

## 📖 Description
In sophisticated GUI system architectures, managing UI asset uniformity across disparate entry triggers is highly complex. If a developer manually configures text, icons, and tooltips separately for a button and a menu item, tracking mutations becomes error-prone. This project eliminates this redundancy by exploiting the internal metadata key-value store of **`AbstractAction`**. By setting standard properties like **`Action.NAME`**, **`Action.SHORT_DESCRIPTION`**, and **`Action.SMALL_ICON`** inside a single custom action, Java Swing automatically transfers these visual and behavioral traits onto any attached target components, including a **`JButton`** and a **`JMenuItem`**.

## 📋 Requirements Compliance
- **Metadata Encapsulation**: Programmed name, tooltip short description, and custom icon fields directly inside the action object.
- **Automated Component Styling**: Verified that both the button and the menu item dynamically inherited identical text labels and icon visuals.
- **Hover Tooltip Verification**: Attached an explicit short description mapping that triggers a native OS tooltip window upon cursor hover.
- **Clean Environment Independence**: Designed a programmatic procedural vector icon to avoid external file dependency issues during verification.

## 🚀 Architectural Stack
- Java 17+ (Java AWT Event Delegation Model, Java Swing)

## 🏗️ Implementation Details
- **ActionProperties**: The central layout configuration frame displaying the shared data control paths.
- **SaveAction**: The unified data container action controlling metadata routing and handling trigger feedback.

## 📋 Expected result
*(Hovering over the button or checking the top menu item displays a synchronized text label, a programmatic square icon, and a "Save file" text tooltip prompt)*
```text
File saving initiated...
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_513/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── ActionProperties.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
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

public class ActionProperties extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ActionProperties app = new ActionProperties();
            app.setVisible(true);
        });
    }

    public ActionProperties() {
        super("Action Properties Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        SaveAction saveAction = new SaveAction();

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem saveMenuItem = new JMenuItem(saveAction);
        fileMenu.add(saveMenuItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 40));
        JButton saveButton = new JButton(saveAction);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));

        controlPanel.add(saveButton);
        add(controlPanel, BorderLayout.CENTER);
    }

    private static class SaveAction extends AbstractAction {

        public SaveAction() {
 
            putValue(Action.NAME, "Save");
            putValue(Action.SHORT_DESCRIPTION, "Save file");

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
            System.out.println("File saving initiated...");
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
