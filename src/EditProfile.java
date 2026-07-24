package loginpage;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class EditProfile extends JFrame {

    String username;

    JTextField fullnameField;
    JTextField emailField;
    JTextField mobileField;
    JPasswordField passwordField;

    JButton saveBtn;
    JButton backBtn;

    public EditProfile(String username) {

        this.username = username;

        setTitle("Edit Profile");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240,245,255));

        JLabel title = new JLabel("Edit Profile");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(170,20,200,40);
        panel.add(title);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(50,80,100,30);
        panel.add(userLabel);

        JTextField usernameField = new JTextField(username);
        usernameField.setBounds(180,80,220,35);
        usernameField.setEditable(false);
        panel.add(usernameField);

        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setBounds(50,140,100,30);
        panel.add(nameLabel);

        fullnameField = new JTextField();
        fullnameField.setBounds(180,140,220,35);
        panel.add(fullnameField);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(50,200,100,30);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(180,200,220,35);
        panel.add(emailField);

        JLabel mobileLabel = new JLabel("Mobile");
        mobileLabel.setBounds(50,260,100,30);
        panel.add(mobileLabel);

        mobileField = new JTextField();
        mobileField.setBounds(180,260,220,35);
        panel.add(mobileField);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(50,320,100,30);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(180,320,220,35);
        panel.add(passwordField);

        saveBtn = new JButton("Save Changes");
        saveBtn.setBounds(80,390,140,40);
        saveBtn.setBackground(new Color(22,163,74));
        saveBtn.setForeground(Color.WHITE);
        panel.add(saveBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(260,390,140,40);
        backBtn.setBackground(new Color(220,38,38));
        backBtn.setForeground(Color.WHITE);
        panel.add(backBtn);

        add(panel);

        loadProfile();

        saveBtn.addActionListener(e -> saveProfile());

        backBtn.addActionListener(e -> {

            new CitizenDashboard(username).setVisible(true);
            dispose();

        });

    }

   
        private void loadProfile() {

        try (

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM users WHERE username=?");

        ) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                fullnameField.setText(rs.getString("fullname"));
                emailField.setText(rs.getString("email"));
                mobileField.setText(rs.getString("mobile"));
                passwordField.setText(rs.getString("password"));

            }

            rs.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

    private void saveProfile() {

        String fullname = fullnameField.getText().trim();
        String email = emailField.getText().trim();
        String mobile = mobileField.getText().trim();
        String password = String.valueOf(passwordField.getPassword());

        if (fullname.isEmpty() ||
            email.isEmpty() ||
            mobile.isEmpty() ||
            password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields.");

            return;
        }

        try (

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(

                        "UPDATE users SET fullname=?, email=?, mobile=?, password=? WHERE username=?");

        ) {

            ps.setString(1, fullname);
            ps.setString(2, email);
            ps.setString(3, mobile);
            ps.setString(4, password);
            ps.setString(5, username);

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Profile Updated Successfully!");

                new CitizenDashboard(username).setVisible(true);

                dispose();

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }
}
