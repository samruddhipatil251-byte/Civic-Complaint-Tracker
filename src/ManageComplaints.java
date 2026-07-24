package loginpage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ManageComplaints extends JFrame {

    JTable table;
    DefaultTableModel model;

    JTextField searchField;

    JButton searchBtn;
    JButton refreshBtn;
    JButton updateBtn;
    JButton deleteBtn;
    JButton backBtn;

    JLabel imageLabel;

    public ManageComplaints() {

        setTitle("Manage Complaints");
        setSize(1150, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Manage Complaints", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Username");
        model.addColumn("Category");
        model.addColumn("Title");
        model.addColumn("Description");
        model.addColumn("Location");
        model.addColumn("Status");
        model.addColumn("Date");
        model.addColumn("Photo");

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane tableScroll = new JScrollPane(table);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setPreferredSize(new Dimension(280, 500));

        JLabel photoTitle = new JLabel("Complaint Photo", JLabel.CENTER);
        photoTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        rightPanel.add(photoTitle, BorderLayout.NORTH);

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        rightPanel.add(imageLabel, BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                tableScroll,
                rightPanel);

        splitPane.setDividerLocation(820);

        panel.add(splitPane, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        bottom.add(new JLabel("Search Username"));

        searchField = new JTextField(15);
        bottom.add(searchField);

        searchBtn = new JButton("Search");
        refreshBtn = new JButton("Refresh");
        updateBtn = new JButton("Update Status");
        deleteBtn = new JButton("Delete");
        backBtn = new JButton("Back");

        searchBtn.setBackground(new Color(37,99,235));
        searchBtn.setForeground(Color.WHITE);

        refreshBtn.setBackground(new Color(22,163,74));
        refreshBtn.setForeground(Color.WHITE);

        updateBtn.setBackground(new Color(249,115,22));
        updateBtn.setForeground(Color.WHITE);

        deleteBtn.setBackground(new Color(220,38,38));
        deleteBtn.setForeground(Color.WHITE);

        backBtn.setBackground(Color.GRAY);
        backBtn.setForeground(Color.WHITE);

        bottom.add(searchBtn);
        bottom.add(refreshBtn);
        bottom.add(updateBtn);
        bottom.add(deleteBtn);
        bottom.add(backBtn);

        panel.add(bottom, BorderLayout.SOUTH);

        add(panel);

        loadComplaints();

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                showImage();
            }

        });

        searchBtn.addActionListener(e -> searchComplaint());

        refreshBtn.addActionListener(e -> {

            searchField.setText("");
            loadComplaints();

        });

        updateBtn.addActionListener(e -> updateStatus());

        deleteBtn.addActionListener(e -> deleteComplaint());

        backBtn.addActionListener(e -> {

            new StaffDashboard().setVisible(true);
            dispose();

        });

    }
        private void loadComplaints() {

        model.setRowCount(0);

        try (
                Connection con = DatabaseConnection.connect();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(
                        "SELECT * FROM complaints ORDER BY complaint_date DESC");
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("complaint_id"),
                        rs.getString("username"),
                        rs.getString("category"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("location"),
                        rs.getString("status"),
                        rs.getTimestamp("complaint_date"),
                        rs.getString("image_path")

                });

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

    private void searchComplaint() {

        model.setRowCount(0);

        try (

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(

                        "SELECT * FROM complaints WHERE username LIKE ? ORDER BY complaint_date DESC");

        ) {

            ps.setString(1, "%" + searchField.getText().trim() + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("complaint_id"),
                        rs.getString("username"),
                        rs.getString("category"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("location"),
                        rs.getString("status"),
                        rs.getTimestamp("complaint_date"),
                        rs.getString("image_path")

                });

            }

            rs.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }
        private void showImage() {

        int row = table.getSelectedRow();

        if (row == -1)
            return;

        String path = String.valueOf(model.getValueAt(row, 8));

        if (path == null || path.trim().isEmpty() || path.equals("null")) {

            imageLabel.setIcon(null);
            imageLabel.setText("No Image");
            return;

        }

        ImageIcon icon = new ImageIcon(path);

        Image img = icon.getImage().getScaledInstance(
                250,
                220,
                Image.SCALE_SMOOTH);

        imageLabel.setText("");
        imageLabel.setIcon(new ImageIcon(img));

    }

    private void updateStatus() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a complaint.");

            return;

        }

        int complaintId = Integer.parseInt(
                model.getValueAt(row, 0).toString());

        String[] status = {
                "Pending",
                "In Progress",
                "Resolved"
        };

        String newStatus = (String) JOptionPane.showInputDialog(
                this,
                "Select New Status",
                "Update Status",
                JOptionPane.PLAIN_MESSAGE,
                null,
                status,
                status[0]);

        if (newStatus == null)
            return;

        try (

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE complaints SET status=? WHERE complaint_id=?");

        ) {

            ps.setString(1, newStatus);
            ps.setInt(2, complaintId);

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Status Updated Successfully!");

                loadComplaints();

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

    private void deleteComplaint() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a complaint.");

            return;

        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this complaint?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (option != JOptionPane.YES_OPTION)
            return;

        try (

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM complaints WHERE complaint_id=?");

        ) {

            ps.setInt(1,
                    Integer.parseInt(
                            model.getValueAt(row, 0).toString()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint Deleted Successfully!");

            loadComplaints();

            imageLabel.setIcon(null);
            imageLabel.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

}
