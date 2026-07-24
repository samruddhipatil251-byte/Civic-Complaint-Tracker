package loginpage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import static javax.swing.JFrame.EXIT_ON_CLOSE;

public class ViewComplaints extends JFrame {

    JTable table;
    DefaultTableModel model;

    JTextField searchField;

    JButton refreshBtn;
    JButton searchBtn;
    JButton backBtn;

    String username;

    public ViewComplaints(String username) {

        this.username = username;

        setTitle("View My Complaints");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("My Complaints", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        model = new DefaultTableModel();

        model.addColumn("Complaint ID");
        model.addColumn("Category");
        model.addColumn("Title");
        model.addColumn("Description");
        model.addColumn("Location");
        model.addColumn("Status");

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(table);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        bottomPanel.add(new JLabel("Search Title:"));

        searchField = new JTextField(15);
        bottomPanel.add(searchField);

        searchBtn = new JButton("Search");
        refreshBtn = new JButton("Refresh");
        backBtn = new JButton("Back");

        searchBtn.setBackground(new Color(37,99,235));
        searchBtn.setForeground(Color.WHITE);

        refreshBtn.setBackground(new Color(22,163,74));
        refreshBtn.setForeground(Color.WHITE);

        backBtn.setBackground(new Color(220,38,38));
        backBtn.setForeground(Color.WHITE);

        bottomPanel.add(searchBtn);
        bottomPanel.add(refreshBtn);
        bottomPanel.add(backBtn);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        loadComplaints();

        refreshBtn.addActionListener(e -> {

            searchField.setText("");
            loadComplaints();

        });

        searchBtn.addActionListener(e -> searchComplaint());

        backBtn.addActionListener(e -> {

            new CitizenDashboard(username).setVisible(true);
            dispose();

        });

    }

    private void loadComplaints() {

        model.setRowCount(0);

        try (

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM complaints WHERE username=?");

        ) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("complaint_id"),
                        rs.getString("category"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("location"),
                        rs.getString("status")

                });

            }

            rs.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

    private void searchComplaint() {

        String title = searchField.getText().trim();

        model.setRowCount(0);

        try (

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM complaints WHERE username=? AND title LIKE ?");

        ) {

            ps.setString(1, username);
            ps.setString(2, "%" + title + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("complaint_id"),
                        rs.getString("category"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("location"),
                        rs.getString("status")

                });

            }

            rs.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

}

