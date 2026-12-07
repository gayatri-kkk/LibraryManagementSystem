
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Dashboard extends JFrame {

    JLabel totalValue, availableValue, issuedValue;

    Color navy = new Color(25, 35, 55);
    Color blue = new Color(55, 105, 180);
    Color background = new Color(242, 245, 250);
    Color textColor = new Color(45, 55, 70);

    public Dashboard() {

        setTitle("Library Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(235, 700));

        JLabel heading = new JLabel(
            "<html><center>LIBRARY<br>SYSTEM</center></html>",
            SwingConstants.CENTER
        );

        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setBorder(new EmptyBorder(30, 10, 30, 10));

        sidebar.add(heading, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridLayout(5, 1, 0, 12));
        menuPanel.setBackground(navy);
        menuPanel.setBorder(new EmptyBorder(10, 15, 200, 15));

        String[] menu = {
            "Dashboard",
            "Manage Books",
            "Manage Members",
            "View Records",
            "Logout"
        };

        for (String item : menu) {

            JButton button = new JButton(item);

            button.setForeground(Color.WHITE);
            button.setBackground(new Color(40, 55, 80));
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            button.addMouseListener(new java.awt.event.MouseAdapter() {

                public void mouseEntered(java.awt.event.MouseEvent e) {
                    button.setBackground(blue);
                }

                public void mouseExited(java.awt.event.MouseEvent e) {
                    button.setBackground(new Color(40, 55, 80));
                }
            });

            button.addActionListener(e -> {

                switch (item) {

                    case "Dashboard":
                        refreshCounts();
                        break;

                    case "Manage Books":
                        new BookManagement();
                        break;

                    case "Manage Members":
                        new MemberManagement();
                        break;

                    case "View Records":
                        JOptionPane.showMessageDialog(
                            this, "View Records coming soon!"
                        );
                        break;

                    case "Logout":

                        int choice = JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to exit?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                        );

                        if (choice == JOptionPane.YES_OPTION) {
                            System.exit(0);
                        }

                        break;
                }
            });

            menuPanel.add(button);
        }

        sidebar.add(menuPanel, BorderLayout.CENTER);

        JPanel main = new JPanel(new BorderLayout(20, 25));
        main.setBackground(background);
        main.setBorder(new EmptyBorder(30, 30, 30, 30));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(textColor);

        JLabel subtitle = new JLabel(
            "Welcome to your Library Management System"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(110, 120, 135));

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setOpaque(false);

        headingPanel.add(title);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        header.add(headingPanel, BorderLayout.WEST);
        main.add(header, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setOpaque(false);
        cards.setPreferredSize(new Dimension(800, 180));

        totalValue = createCard(cards, "TOTAL BOOKS", blue);
        availableValue = createCard(
            cards, "AVAILABLE BOOKS", new Color(35, 150, 110)
        );
        issuedValue = createCard(
            cards, "ISSUED BOOKS", new Color(225, 150, 55)
        );

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        content.add(cards);
        content.add(Box.createVerticalStrut(25));

        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.setBackground(Color.WHITE);
        welcomePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 230, 238)
                ),
                new EmptyBorder(25, 25, 25, 25)
            )
        );

        JLabel welcomeTitle = new JLabel("Library Management");
        welcomeTitle.setFont(new Font("Arial", Font.BOLD, 21));
        welcomeTitle.setForeground(textColor);

        JLabel welcomeText = new JLabel(
            "<html>Manage your library efficiently from one place.<br>" +
            "Use the sidebar to manage books and members.</html>"
        );

        welcomeText.setFont(new Font("Arial", Font.PLAIN, 15));
        welcomeText.setForeground(new Color(110, 120, 135));

        JPanel welcomeContent = new JPanel();
        welcomeContent.setLayout(
            new BoxLayout(welcomeContent, BoxLayout.Y_AXIS)
        );
        welcomeContent.setOpaque(false);

        welcomeContent.add(welcomeTitle);
        welcomeContent.add(Box.createVerticalStrut(12));
        welcomeContent.add(welcomeText);

        welcomePanel.add(welcomeContent, BorderLayout.CENTER);
        welcomePanel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 150)
        );

        content.add(welcomePanel);

        main.add(content, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        refreshCounts();

        setVisible(true);
    }

    private JLabel createCard(
        JPanel cards, String name, Color accent
    ) {

        JPanel card = new JPanel(new BorderLayout(10, 15));
        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 230, 238)
                ),
                new EmptyBorder(18, 18, 18, 18)
            )
        );

        JPanel accentBar = new JPanel();
        accentBar.setBackground(accent);
        accentBar.setPreferredSize(new Dimension(5, 5));

        JLabel label = new JLabel(name);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(100, 110, 125));

        JLabel value = new JLabel("0");
        value.setFont(new Font("Arial", Font.BOLD, 36));
        value.setForeground(textColor);

        card.add(accentBar, BorderLayout.NORTH);
        card.add(label, BorderLayout.CENTER);
        card.add(value, BorderLayout.SOUTH);

        cards.add(card);

        return value;
    }

    private void refreshCounts() {

        totalValue.setText(
            String.valueOf(
                getBookCount("SELECT COUNT(*) FROM books")
            )
        );

        availableValue.setText(
            String.valueOf(
                getBookCount(
                    "SELECT COUNT(*) FROM books WHERE status='Available'"
                )
            )
        );

        issuedValue.setText(
            String.valueOf(
                getBookCount(
                    "SELECT COUNT(*) FROM books WHERE status='Issued'"
                )
            )
        );
    }

    private int getBookCount(String query) {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return 0;
            }

            try (
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
            ) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dashboard());
    }
}
