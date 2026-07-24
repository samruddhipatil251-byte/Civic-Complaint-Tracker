package loginpage;

import javax.swing.*;
import java.awt.*;
import static javax.swing.JFrame.EXIT_ON_CLOSE;

public class CitizenDashboard extends JFrame {

    String username;

    JButton complaintBtn;
    JButton viewBtn;
    JButton profileBtn;
    JButton logoutBtn;

    public CitizenDashboard(String username) {

        this.username = username;

        setTitle("Citizen Dashboard");
        setSize(550, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240,245,255));

       
        JLabel title = new JLabel("Citizen Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(145, 25, 300, 35);
        panel.add(title);

   
        JLabel welcome = new JLabel("Welcome, " + username + "!");
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        welcome.setBounds(140, 75, 250, 30);
        panel.add(welcome);

       
        complaintBtn = new JButton("Register Complaint");
        complaintBtn.setBounds(150, 140, 230, 40);
        complaintBtn.setBackground(new Color(37,99,235));
        complaintBtn.setForeground(Color.WHITE);
        complaintBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        complaintBtn.setFocusPainted(false);
        panel.add(complaintBtn);

   
        viewBtn = new JButton("View My Complaints");
        viewBtn.setBounds(150, 200, 230, 40);
        viewBtn.setBackground(new Color(22,163,74));
        viewBtn.setForeground(Color.WHITE);
        viewBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        viewBtn.setFocusPainted(false);
        panel.add(viewBtn);

       
        profileBtn = new JButton("Edit Profile");
        profileBtn.setBounds(150, 260, 230, 40);
        profileBtn.setBackground(new Color(249,115,22));
        profileBtn.setForeground(Color.WHITE);
        profileBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        profileBtn.setFocusPainted(false);
        panel.add(profileBtn);

 
        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(150, 320, 230, 40);
        logoutBtn.setBackground(new Color(220,38,38));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logoutBtn.setFocusPainted(false);
        panel.add(logoutBtn);

        add(panel);

       
        complaintBtn.addActionListener(e -> {
            new RegisterComplaint(username).setVisible(true);
            dispose();
        });

       
        viewBtn.addActionListener(e -> {
            new ViewComplaints(username).setVisible(true);
            dispose();
        });

 
        profileBtn.addActionListener(e -> {

    new EditProfile(username).setVisible(true);

    dispose();

});
        logoutBtn.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                new Loginpage().setVisible(true);
                dispose();
            }
        });
    }
}
