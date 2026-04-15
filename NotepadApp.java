import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class NotepadApp extends JFrame implements ActionListener {

    JTextArea textArea;
    JMenuBar menuBar;
    JMenu fileMenu, editMenu, formatMenu;
    JMenuItem newItem, openItem, saveItem, exitItem;
    JMenuItem cutItem, copyItem, pasteItem, selectAllItem;
    JMenuItem fontItem, colorItem;

    JFileChooser fileChooser;

    public NotepadApp() {
        setTitle("Simple Notepad");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Text Area
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setMargin(new Insets(5, 5, 5, 5));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane);

        // Menu Bar
        menuBar = new JMenuBar();

        // File Menu
        fileMenu = new JMenu("File");
        newItem = new JMenuItem("New");
        openItem = new JMenuItem("Open");
        saveItem = new JMenuItem("Save");
        exitItem = new JMenuItem("Exit");

        // Edit Menu
        editMenu = new JMenu("Edit");
        cutItem = new JMenuItem("Cut");
        copyItem = new JMenuItem("Copy");
        pasteItem = new JMenuItem("Paste");
        selectAllItem = new JMenuItem("Select All");

        // Format Menu
        formatMenu = new JMenu("Format");
        fontItem = new JMenuItem("Change Font");
        colorItem = new JMenuItem("Change Color");

        // Add items to menus
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(exitItem);

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.add(selectAllItem);

        formatMenu.add(fontItem);
        formatMenu.add(colorItem);

        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);

        setJMenuBar(menuBar);

        // File chooser
        fileChooser = new JFileChooser();

        // Add ActionListeners
        newItem.addActionListener(this);
        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        exitItem.addActionListener(this);

        cutItem.addActionListener(this);
        copyItem.addActionListener(this);
        pasteItem.addActionListener(this);
        selectAllItem.addActionListener(this);

        fontItem.addActionListener(this);
        colorItem.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // File Menu Actions
        if (e.getSource() == newItem) {
            textArea.setText("");
        }

        else if (e.getSource() == openItem) {
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    textArea.read(reader, null);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error opening file");
                }
            }
        }

        else if (e.getSource() == saveItem) {
            int result = fileChooser.showSaveDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                    textArea.write(writer);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error saving file");
                }
            }
        }

        else if (e.getSource() == exitItem) {
            System.exit(0);
        }

        // Edit Menu Actions
        else if (e.getSource() == cutItem) {
            textArea.cut();
        }

        else if (e.getSource() == copyItem) {
            textArea.copy();
        }

        else if (e.getSource() == pasteItem) {
            textArea.paste();
        }

        else if (e.getSource() == selectAllItem) {
            textArea.selectAll();
        }

        // Format Menu Actions
        else if (e.getSource() == fontItem) {
            String fontName = JOptionPane.showInputDialog(this, "Enter Font Name (e.g., Arial):");
            String fontSizeStr = JOptionPane.showInputDialog(this, "Enter Font Size:");
            
            try {
                int fontSize = Integer.parseInt(fontSizeStr);
                Font font = new Font(fontName, Font.PLAIN, fontSize);
                textArea.setFont(font);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid font or size");
            }
        }

        else if (e.getSource() == colorItem) {
            Color color = JColorChooser.showDialog(this, "Choose Text Color", Color.BLACK);
            if (color != null) {
                textArea.setForeground(color);
            }
        }
    }

    public static void main(String[] args) {
        new NotepadApp();
    }
}