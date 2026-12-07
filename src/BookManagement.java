
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class BookManagement extends JFrame {

    JTextField idField, titleField, authorField, categoryField;
    JTextField searchField;
    JComboBox<String> statusBox;
    JTable table;
    DefaultTableModel model;

    Color navy = new Color(25, 35, 55);
    Color blue = new Color(55, 105, 180);
    Color background = new Color(242, 245, 250);
    Color textColor = new Color(45, 55, 70);

    public BookManagement() {

        setTitle("Book Management");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(background);

        // HEADER

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(22, 30, 22, 30));

        JLabel heading = new JLabel("Book Management");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Add, update, search and manage books");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(205, 215, 230));

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setOpaque(false);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(6));
        headingPanel.add(subtitle);

        header.add(headingPanel, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // MAIN PANEL

        JPanel main = new JPanel(new BorderLayout(15, 18));
        main.setBackground(background);
        main.setBorder(new EmptyBorder(22, 25, 25, 25));

        // FORM PANEL

        JPanel formCard = new JPanel(new BorderLayout(10, 15));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                new EmptyBorder(20, 22, 20, 22)
            )
        );

        JLabel formTitle = new JLabel("Book Details");
        formTitle.setFont(new Font("Arial", Font.BOLD, 19));
        formTitle.setForeground(textColor);

        JPanel form = new JPanel(new GridLayout(2, 4, 15, 12));
        form.setBackground(Color.WHITE);

        idField = createField();
        idField.setEditable(false);

        titleField = createField();
        authorField = createField();
        categoryField = createField();

        statusBox = new JComboBox<>(
            new String[]{"Available", "Issued"}
        );

        statusBox.setFont(new Font("Arial", Font.PLAIN, 14));

        addFormField(form, "Book ID", idField);
        addFormField(form, "Title", titleField);
        addFormField(form, "Author", authorField);
        addFormField(form, "Category", categoryField);

        JPanel statusPanel = new JPanel(new BorderLayout(5, 5));
        statusPanel.setBackground(Color.WHITE);

        JLabel statusLabel = new JLabel("Status");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 13));
        statusLabel.setForeground(textColor);

        statusPanel.add(statusLabel, BorderLayout.NORTH);
        statusPanel.add(statusBox, BorderLayout.CENTER);

        JPanel formBottom = new JPanel(new BorderLayout());
        formBottom.setBackground(Color.WHITE);
        formBottom.add(statusPanel, BorderLayout.WEST);

        JPanel formContent = new JPanel(new BorderLayout(10, 15));
        formContent.setBackground(Color.WHITE);
        formContent.add(formTitle, BorderLayout.NORTH);
        formContent.add(form, BorderLayout.CENTER);
        formContent.add(formBottom, BorderLayout.SOUTH);

        formCard.add(formContent, BorderLayout.CENTER);

        // BUTTON PANEL

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actions.setBackground(Color.WHITE);

        JButton addButton = createButton("Add Book", new Color(55, 105, 180));
        JButton updateButton = createButton("Update", new Color(35, 145, 105));
        JButton deleteButton = createButton("Delete", new Color(205, 65, 65));
        JButton clearButton = createButton("Clear", new Color(100, 110, 125));

        actions.add(addButton);
        actions.add(updateButton);
        actions.add(deleteButton);
        actions.add(clearButton);

        JPanel formSection = new JPanel(new BorderLayout(0, 12));
        formSection.setOpaque(false);
        formSection.add(formCard, BorderLayout.CENTER);
        formSection.add(actions, BorderLayout.SOUTH);

        // TABLE PANEL

        JPanel tableCard = new JPanel(new BorderLayout(10, 12));
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                new EmptyBorder(18, 20, 20, 20)
            )
        );

        JPanel tableTop = new JPanel(new BorderLayout());
        tableTop.setBackground(Color.WHITE);

        JLabel tableTitle = new JLabel("Books List");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 19));
        tableTitle.setForeground(textColor);

        searchField = createField();
        searchField.setPreferredSize(new Dimension(190, 35));

        JButton searchButton = createButton("Search", blue);
        JButton viewButton = createButton("View All", new Color(80, 90, 110));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchPanel.setBackground(Color.WHITE);

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(viewButton);

        tableTop.add(tableTitle, BorderLayout.WEST);
        tableTop.add(searchPanel, BorderLayout.EAST);

        model = new DefaultTableModel(
            new String[]{"ID", "Title", "Author", "Category", "Status"}, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(textColor);
        table.setGridColor(new Color(235, 238, 243));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(215, 230, 250));
        table.setSelectionForeground(textColor);
        table.setFillsViewportHeight(true);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setBackground(navy);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("Arial", Font.BOLD, 13));
        tableHeader.setPreferredSize(new Dimension(0, 40));
        tableHeader.setReorderingAllowed(false);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

            public Component getTableCellRendererComponent(
                JTable table, Object value, boolean selected,
                boolean focused, int row, int column
            ) {

                Component component = super.getTableCellRendererComponent(
                    table, value, selected, focused, row, column
                );

                if (selected) {
                    component.setBackground(new Color(215, 230, 250));
                } else if (row % 2 == 0) {
                    component.setBackground(Color.WHITE);
                } else {
                    component.setBackground(new Color(245, 247, 251));
                }

                component.setForeground(textColor);
                setBorder(new EmptyBorder(0, 10, 0, 10));

                return component;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(225, 230, 238)
        ));

        tableCard.add(tableTop, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setOpaque(false);
        center.add(formSection, BorderLayout.NORTH);
        center.add(tableCard, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        // BUTTON ACTIONS

        addButton.addActionListener(e -> addBook());
        updateButton.addActionListener(e -> updateBook());
        deleteButton.addActionListener(e -> deleteBook());
        clearButton.addActionListener(e -> clearFields());
        searchButton.addActionListener(e -> searchBook());
        viewButton.addActionListener(e -> {
            searchField.setText("");
            loadBooks();
        });

        searchField.addActionListener(e -> searchBook());

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                int row = table.getSelectedRow();

                idField.setText(model.getValueAt(row, 0).toString());
                titleField.setText(model.getValueAt(row, 1).toString());
                authorField.setText(model.getValueAt(row, 2).toString());
                categoryField.setText(model.getValueAt(row, 3).toString());
                statusBox.setSelectedItem(
                    model.getValueAt(row, 4).toString()
                );
            }
        });

        loadBooks();

        setVisible(true);
    }

    // FIELD DESIGN

    private JTextField createField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(150, 35));
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 218, 230)),
                new EmptyBorder(5, 9, 5, 9)
            )
        );

        return field;
    }

    private void addFormField(
        JPanel panel, String name, JTextField field
    ) {

        JPanel item = new JPanel(new BorderLayout(5, 5));
        item.setBackground(Color.WHITE);

        JLabel label = new JLabel(name);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(textColor);

        item.add(label, BorderLayout.NORTH);
        item.add(field, BorderLayout.CENTER);

        panel.add(item);
    }

    // BUTTON DESIGN

    private JButton createButton(String name, Color color) {

        JButton button = new JButton(name);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(115, 36));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    // LOAD BOOKS

    void loadBooks() {

        model.setRowCount(0);

        try (
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books")
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getString("status")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // ADD BOOK

    void addBook() {

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        if (title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter the book title and author."
            );
            return;
        }

        String sql = "INSERT INTO books(title, author, category, status) VALUES(?,?,?,?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, categoryField.getText().trim());
            ps.setString(4, statusBox.getSelectedItem().toString());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Added Successfully!");

            clearFields();
            loadBooks();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // UPDATE BOOK

    void updateBook() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a book first.");
            return;
        }

        String sql = "UPDATE books SET title=?, author=?, category=?, status=? WHERE id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, titleField.getText().trim());
            ps.setString(2, authorField.getText().trim());
            ps.setString(3, categoryField.getText().trim());
            ps.setString(4, statusBox.getSelectedItem().toString());
            ps.setInt(5, Integer.parseInt(idField.getText()));

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Book Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Book not found.");
            }

            clearFields();
            loadBooks();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // DELETE BOOK

    void deleteBook() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a book first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this book?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM books WHERE id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, Integer.parseInt(idField.getText()));
            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Book Deleted Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Book not found.");
            }

            clearFields();
            loadBooks();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // SEARCH BOOK

    void searchBook() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a title to search.");
            return;
        }

        model.setRowCount(0);

        String sql = "SELECT * FROM books WHERE title LIKE ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + search + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getString("status")
                    });
                }
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No books found.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // CLEAR FIELDS

    void clearFields() {

        idField.setText("");
        titleField.setText("");
        authorField.setText("");
        categoryField.setText("");
        statusBox.setSelectedIndex(0);

        table.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new BookManagement());
    }
}
