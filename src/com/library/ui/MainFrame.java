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

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(form, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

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

        library.add(new Book(library.getNextId(), "One Piece", 1997, "Eiichiro Oda", "Fiction"));
        library.add(new Book(library.getNextId(), "Dragon Ball", 1984, "Akira Toriyama", "History"));
        library.add(new Book(library.getNextId(), "Naruto", 1999, "Masashi Kishimoto", "Science"));
        library.add(new Magazine(library.getNextId(), "Guinness World Record", 2020, 5));
        refreshTable();
    }

    private void refreshTable() {
        showItems(library.getAll());
    }

    private void showItems(ArrayList<LibraryItem> items) {
        model.setRowCount(0);
        for (LibraryItem item : items) {
            String author = "-";
            String genre = "Magazine";
            if (item instanceof Book) {
                Book b = (Book) item;
                author = b.getAuthor();
                genre = b.getGenre();
            }
            model.addRow(new Object[]{
                    item.getId(), item.getTitle(), author,
                    item.getYear(), genre, item.getStatus()
            });
        }
    }

    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Please select a row first.");
            return null;
        }
        int id = (int) model.getValueAt(row, 0);
        return library.findById(id);
    }

    private void fillForm(LibraryItem item) {
        titleField.setText(item.getTitle());
        yearField.setText(String.valueOf(item.getYear()));
        authorField.setText("");
        genreBox.setSelectedIndex(0);
        if (item instanceof Book) {
            Book b = (Book) item;
            authorField.setText(b.getAuthor());
            genreBox.setSelectedItem(b.getGenre());
        }
    }

    private int checkInput(boolean needsAuthor) {
        if (titleField.getText().trim().isEmpty()) {
            showError("Title cannot be empty.");
            return -1;
        }
        if (needsAuthor && authorField.getText().trim().isEmpty()) {
            showError("Author cannot be empty.");
            return -1;
        }
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            int currentYear = Year.now().getValue();
            if (year < 1450 || year > currentYear) {
                showError("Year must be from 1450 to " + currentYear + ".");
                return -1;
            }
            return year;
        } catch (NumberFormatException ex) {
            showError("Year must be a whole number.");
            return -1;
        }
    }

    private void addBook() {
        int year = checkInput(true);
        if (year == -1) {
            return;
        }
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String genre = (String) genreBox.getSelectedItem();

        library.add(new Book(library.getNextId(), title, year, author, genre));
        refreshTable();
        clearForm();
    }

    private void editItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int year = checkInput(item instanceof Book);
        if (year == -1) {
            return;
        }
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String genre = (String) genreBox.getSelectedItem();

        library.update(item, title, year, author, genre);
        refreshTable();
        clearForm();
    }

    private void deleteItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Delete \"" + item.getTitle() + "\"?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            library.remove(item);
            refreshTable();
            clearForm();
        }
    }

    private void borrowItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (item.isBorrowed()) {
            showError("This item is already borrowed.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (name == null) {
            return;
        }
        if (name.trim().isEmpty()) {
            showError("Borrower name cannot be empty.");
            return;
        }
        item.borrow(name.trim());
        refreshTable();
    }

    private void returnItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!item.isBorrowed()) {
            showError("This item is not borrowed.");
            return;
        }
        item.returnItem();
        refreshTable();
    }

    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}