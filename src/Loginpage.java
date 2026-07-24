package loginpage;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Loginpage extends JFrame {

    JTextField username;
    JPasswordField password;
    JComboBox<String> role;
    JButton login;

    public Loginpage() {

        setTitle("Citizen Complaint Management System");
        setSize(450, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 255));

        JLabel title = new JLabel("Citizen Complaint System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBounds(55, 35, 350, 40);
        panel.add(title);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setBounds(60, 110, 100, 30);
        panel.add(userLabel);

        username = new JTextField();
        username.setBounds(160, 110, 210, 35);
        panel.add(username);

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setBounds(60, 170, 100, 30);
        panel.add(passLabel);

        password = new JPasswordField();
        password.setBounds(160, 170, 210, 35);
        panel.add(password);

        JLabel roleLabel = new JLabel("Login As");
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        roleLabel.setBounds(60, 230, 100, 30);
        panel.add(roleLabel);

        String[] roles = {"Citizen", "Staff"};
        role = new JComboBox<>(roles);
        role.setBounds(160, 230, 210, 35);
        panel.add(role);

        login = new JButton("LOGIN");
        login.setBounds(130, 320, 180, 45);
        login.setBackground(new Color(37, 99, 235));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setFont(new Font("Segoe UI", Font.BOLD, 16));
        panel.add(login);
       

        login.addActionListener(e -> loginUser());
       
        JButton register = new JButton("Register");

register.setBounds(130,380,180,40);

panel.add(register);

register.addActionListener(e ->{
    new Register().setVisible(true);
    dispose();
});

        add(panel);
    }

    private void loginUser() {

        String user = username.getText().trim();
        String pass = String.valueOf(password.getPassword());
        String selectedRole = role.getSelectedItem().toString();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Username and Password.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        login.setEnabled(false);

        try (
                Connection con = DatabaseConnection.connect();
                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM users WHERE username=? AND password=? AND role=?")
        ) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Unable to connect to the database.",
                        "Connection Error",
                        JOptionPane.ERROR_MESSAGE);
                login.setEnabled(true);
                return;
            }

            ps.setString(1, user);
            ps.setString(2, pass);
            ps.setString(3, selectedRole);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                if (selectedRole.equals("Citizen")) {

                    new CitizenDashboard(user).setVisible(true);

                } else {

                    new StaffDashboard().setVisible(true);

                }

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username, Password or Role.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);

                password.setText("");
                password.requestFocus();

            }

            rs.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

        } finally {

            login.setEnabled(true);

        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new Loginpage().setVisible(true);

        });

    }
}



