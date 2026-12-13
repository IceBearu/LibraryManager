package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.Year;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    static {
        Color dark = new Color(30, 30, 30);
        Color field = new Color(50, 50, 50);
        Color button = new Color(60, 90, 140);
        Color text = new Color(235, 235, 235);
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Could not set the theme.");
        }
        for (String name : new String[]{"Panel", "OptionPane", "Viewport", "ScrollPane"}) {
            UIManager.put(name + ".background", dark);
        }
        for (String name : new String[]{"TextField", "Table", "TableHeader"}) {
            UIManager.put(name + ".background", field);
            UIManager.put(name + ".foreground", text);
        }
        UIManager.put("ComboBox.background", new Color(190, 190, 190));
        UIManager.put("ComboBox.foreground", Color.BLACK);
        UIManager.put("Label.foreground", text);
        UIManager.put("OptionPane.messageForeground", text);
        UIManager.put("TextField.caretForeground", text);
        UIManager.put("ComboBox.selectionBackground", button);
        UIManager.put("ComboBox.selectionForeground", text);
        UIManager.put("Table.selectionBackground", button);
        UIManager.put("Table.selectionForeground", text);
        UIManager.put("Button.background", button);
        UIManager.put("Button.foreground", text);
        UIManager.put("Button.select", button.darker());
        UIManager.put("Button.focus", button);
        UIManager.put("Button.gradient", null);
    }

    private Library library = new Library();

    private JTextField titleField = new JTextField();
    private JTextField authorField = new JTextField();
    private JTextField yearField = new JTextField();
    private JTextField searchField = new JTextField(20);
    private JComboBox<String> genreBox = new JComboBox<>(
            new String[]{"Fiction", "Non-Fiction", "Science", "History", "Other"});

    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Title", "Author", "Year", "Genre", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable table = new JTable(model);

    public MainFrame() {
        setTitle("Personal Library Manager");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // top input form
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Author:"));
        form.add(authorField);
        form.add(new JLabel("Year:"));
        form.add(yearField);
        form.add(new JLabel("Genre:"));
        form.add(genreBox);

        // action buttons
        JPanel buttons = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(borrowButton);
        buttons.add(returnButton);

        // search bar
        JPanel searchPanel = new JPanel(new FlowLayout());
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        searchPanel.add(new JLabel("Search title/author:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        JPanel bottom = new JPanel(new GridLayout(2, 1));
        bottom.add(buttons);
        bottom.add(searchPanel);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBook());
        editButton.addActionListener(e -> editItem());
        deleteButton.addActionListener(e -> deleteItem());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());
        searchButton.addActionListener(e -> showItems(library.search(searchField.getText().trim())));
        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        // fill form when clicking a row, show details on double-click
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (table.getSelectedRow() != -1) {
                    LibraryItem item = getSelectedItem();
                    fillForm(item);
                    if (e.getClickCount() == 2) {
                        JOptionPane.showMessageDialog(MainFrame.this, item.getDetails());
                    }
                }
            }
        });
