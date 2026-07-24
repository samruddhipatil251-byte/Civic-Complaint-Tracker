package loginpage;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Register extends JFrame {

    JTextField username;
    JPasswordField password, confirmPassword;

    public Register() {

        setTitle("Citizen Registration");
        setSize(450, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240,245,255));

        JLabel title = new JLabel("Citizen Registration");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBounds(90, 30, 250, 40);
        panel.add(title);

        JLabel user = new JLabel("Username");
        user.setBounds(50,100,100,30);
        panel.add(user);

        username = new JTextField();
        username.setBounds(170,100,200,35);
        panel.add(username);

        JLabel pass = new JLabel("Password");
        pass.setBounds(50,160,100,30);
        panel.add(pass);

        password = new JPasswordField();
        password.setBounds(170,160,200,35);
        panel.add(password);

        JLabel cpass = new JLabel("Confirm Password");
        cpass.setBounds(50,220,120,30);
        panel.add(cpass);

        confirmPassword = new JPasswordField();
        confirmPassword.setBounds(170,220,200,35);
        panel.add(confirmPassword);

        JButton register = new JButton("Register");
        register.setBounds(140,300,150,40);
        panel.add(register);

        JButton back = new JButton("Back");
        back.setBounds(140,360,150,40);
        panel.add(back);

        register.addActionListener(e -> registerUser());

        back.addActionListener(e ->{
            new Loginpage().setVisible(true);
            dispose();
        });

        add(panel);
    }

    void registerUser(){

        String user = username.getText();
        String pass = String.valueOf(password.getPassword());
        String confirm = String.valueOf(confirmPassword.getPassword());

        if(user.isEmpty() || pass.isEmpty() || confirm.isEmpty()){
            JOptionPane.showMessageDialog(this,"Fill all fields");
            return;
        }

        if(!pass.equals(confirm)){
            JOptionPane.showMessageDialog(this,"Passwords do not match");
            return;
        }

        try{

            Connection con = DatabaseConnection.connect();

            PreparedStatement check = con.prepareStatement(
                    "SELECT * FROM users WHERE username=?");

            check.setString(1,user);

            ResultSet rs = check.executeQuery();

            if(rs.next()){
                JOptionPane.showMessageDialog(this,"Username already exists");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(username,password,role) VALUES(?,?,?)");

            ps.setString(1,user);
            ps.setString(2,pass);
            ps.setString(3,"Citizen");

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Registration Successful");

            new Loginpage().setVisible(true);

            dispose();

            ps.close();
            con.close();

        }catch(Exception e){

            JOptionPane.showMessageDialog(this,e.getMessage());

        }

    }

    public static void main(String args[]){
        new Register().setVisible(true);
    }
}
