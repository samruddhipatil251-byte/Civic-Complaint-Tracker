package loginpage;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import static javax.swing.JFrame.EXIT_ON_CLOSE;

public class StaffDashboard extends JFrame {

    JLabel totalLabel;
    JLabel pendingLabel;
    JLabel progressLabel;
    JLabel resolvedLabel;

    JButton manageBtn;
    JButton refreshBtn;
    JButton logoutBtn;

    public StaffDashboard() {

        setTitle("Staff Dashboard");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240,245,255));

        JLabel title = new JLabel("Staff Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(180,20,250,35);
        panel.add(title);

        totalLabel = new JLabel("Total Complaints : 0");
        totalLabel.setFont(new Font("Segoe UI", Font.PLAIN,18));
        totalLabel.setBounds(80,90,250,30);
        panel.add(totalLabel);

        pendingLabel = new JLabel("Pending : 0");
        pendingLabel.setFont(new Font("Segoe UI", Font.PLAIN,18));
        pendingLabel.setBounds(80,140,250,30);
        panel.add(pendingLabel);

        progressLabel = new JLabel("In Progress : 0");
        progressLabel.setFont(new Font("Segoe UI", Font.PLAIN,18));
        progressLabel.setBounds(80,190,250,30);
        panel.add(progressLabel);

        resolvedLabel = new JLabel("Resolved : 0");
        resolvedLabel.setFont(new Font("Segoe UI", Font.PLAIN,18));
        resolvedLabel.setBounds(80,240,250,30);
        panel.add(resolvedLabel);

        manageBtn = new JButton("Manage Complaints");
        manageBtn.setBounds(170,320,250,40);
        manageBtn.setBackground(new Color(37,99,235));
        manageBtn.setForeground(Color.WHITE);
        manageBtn.setFocusPainted(false);

        refreshBtn = new JButton("Refresh");
        refreshBtn.setBounds(170,370,120,40);
        refreshBtn.setBackground(new Color(22,163,74));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);

        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(300,370,120,40);
        logoutBtn.setBackground(new Color(220,38,38));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);

        panel.add(manageBtn);
        panel.add(refreshBtn);
        panel.add(logoutBtn);

        add(panel);

        loadStatistics();

        manageBtn.addActionListener(e -> {

            new ManageComplaints().setVisible(true);
            dispose();

        });

        refreshBtn.addActionListener(e -> loadStatistics());

        logoutBtn.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION);

            if(choice == JOptionPane.YES_OPTION){

                new Loginpage().setVisible(true);
                dispose();

            }

        });

    }

    private void loadStatistics() {

        try (

                Connection con = DatabaseConnection.connect();

                Statement st = con.createStatement();

        ) {

            ResultSet rs;

            rs = st.executeQuery("SELECT COUNT(*) FROM complaints");
            if(rs.next()){
                totalLabel.setText("Total Complaints : " + rs.getInt(1));
            }

            rs = st.executeQuery("SELECT COUNT(*) FROM complaints WHERE status='Pending'");
            if(rs.next()){
                pendingLabel.setText("Pending : " + rs.getInt(1));
            }

            rs = st.executeQuery("SELECT COUNT(*) FROM complaints WHERE status='In Progress'");
            if(rs.next()){
                progressLabel.setText("In Progress : " + rs.getInt(1));
            }

            rs = st.executeQuery("SELECT COUNT(*) FROM complaints WHERE status='Resolved'");
            if(rs.next()){
                resolvedLabel.setText("Resolved : " + rs.getInt(1));
            }

            rs.close();

        }
        catch(Exception e){

            JOptionPane.showMessageDialog(
                    this,
                    "Error : " + e.getMessage());

        }

    }

    public void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}

