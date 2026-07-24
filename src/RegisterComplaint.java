package loginpage;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.*;
import static javax.swing.JFrame.EXIT_ON_CLOSE;

public class RegisterComplaint extends JFrame {

    JTextField txtTitle, txtLocation;
    JTextArea txtDescription;

    JComboBox<String> category;

    JButton submitBtn;
    JButton clearBtn;
    JButton backBtn;
    JButton uploadBtn;

    JLabel imageLabel;

    String username;
    String imagePath = "";

    public RegisterComplaint(String username) {

        this.username = username;

        setTitle("Register Complaint");
        setSize(650,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240,245,255));

        JLabel heading = new JLabel("Complaint Registration");
        heading.setFont(new Font("Segoe UI",Font.BOLD,24));
        heading.setBounds(160,20,320,35);
        panel.add(heading);

        JLabel lblCategory = new JLabel("Category");
        lblCategory.setBounds(60,90,100,30);
        panel.add(lblCategory);

        String categories[] = {
                "Electricity",
                "Water Supply",
                "Road Damage",
                "Garbage",
                "Street Light",
                "Other"
        };

        category = new JComboBox<>(categories);
        category.setBounds(180,90,350,35);
        panel.add(category);

        JLabel lblTitle = new JLabel("Title");
        lblTitle.setBounds(60,145,100,30);
        panel.add(lblTitle);

        txtTitle = new JTextField();
        txtTitle.setBounds(180,145,350,35);
        panel.add(txtTitle);

        JLabel lblDescription = new JLabel("Description");
        lblDescription.setBounds(60,200,100,30);
        panel.add(lblDescription);

        txtDescription = new JTextArea();
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtDescription);
        scroll.setBounds(180,200,350,120);
        panel.add(scroll);

        JLabel lblLocation = new JLabel("Location");
        lblLocation.setBounds(60,340,100,30);
        panel.add(lblLocation);

        txtLocation = new JTextField();
        txtLocation.setBounds(180,340,350,35);
        panel.add(txtLocation);

        JLabel photoLabel = new JLabel("Complaint Photo");
        photoLabel.setBounds(60,400,120,30);
        panel.add(photoLabel);

        uploadBtn = new JButton("Choose Photo");
        uploadBtn.setBounds(180,400,150,35);
        panel.add(uploadBtn);

        imageLabel = new JLabel();
        imageLabel.setBounds(360,390,150,120);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.add(imageLabel);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(60,560,130,40);
        submitBtn.setBackground(new Color(37,99,235));
        submitBtn.setForeground(Color.WHITE);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(240,560,130,40);
        clearBtn.setBackground(new Color(249,115,22));
        clearBtn.setForeground(Color.WHITE);

        backBtn = new JButton("Back");
        backBtn.setBounds(420,560,130,40);
        backBtn.setBackground(new Color(220,38,38));
        backBtn.setForeground(Color.WHITE);

        panel.add(submitBtn);
        panel.add(clearBtn);
        panel.add(backBtn);

        add(panel);

        uploadBtn.addActionListener(e -> uploadImage());

        submitBtn.addActionListener(e -> registerComplaint());

        clearBtn.addActionListener(e -> clearFields());

        backBtn.addActionListener(e -> {

            new CitizenDashboard(username).setVisible(true);
            dispose();

        });

    }

    private void uploadImage() {

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if(result == JFileChooser.APPROVE_OPTION){

            try{

                File selectedFile = chooser.getSelectedFile();

                File folder = new File("ComplaintImages");

                if(!folder.exists()){

                    folder.mkdir();

                }

                String fileName =
                        System.currentTimeMillis()
                        + "_"
                        + selectedFile.getName();

                File destination =
                        new File(folder,fileName);

                Files.copy(
                        selectedFile.toPath(),
                        destination.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );

                imagePath = destination.getPath();

                ImageIcon icon =
                        new ImageIcon(imagePath);

                Image img =
                        icon.getImage().getScaledInstance(
                                150,
                                120,
                                Image.SCALE_SMOOTH);

                imageLabel.setIcon(
                        new ImageIcon(img));

                JOptionPane.showMessageDialog(
                        this,
                        "Photo Uploaded Successfully!");

            }
            catch(IOException ex){

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());

            }

        }

    }
        private void registerComplaint() {

        String title = txtTitle.getText().trim();
        String description = txtDescription.getText().trim();
        String location = txtLocation.getText().trim();
        String selectedCategory = category.getSelectedItem().toString();

        if(title.isEmpty() ||
           description.isEmpty() ||
           location.isEmpty()){

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all the fields.");

            return;
        }

        if(imagePath.isEmpty()){

            JOptionPane.showMessageDialog(
                    this,
                    "Please upload a complaint photo.");

            return;
        }

        try(

                Connection con = DatabaseConnection.connect();

                PreparedStatement ps = con.prepareStatement(

                        "INSERT INTO complaints(username,category,title,description,location,status,image_path) VALUES(?,?,?,?,?,?,?)"

                );

        ){

            ps.setString(1, username);
            ps.setString(2, selectedCategory);
            ps.setString(3, title);
            ps.setString(4, description);
            ps.setString(5, location);
            ps.setString(6, "Pending");
            ps.setString(7, imagePath);

            int result = ps.executeUpdate();

            if(result > 0){

                JOptionPane.showMessageDialog(
                        this,
                        "Complaint Registered Successfully!");

                clearFields();

            }

        }
        catch(Exception e){

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

    private void clearFields(){

        txtTitle.setText("");
        txtDescription.setText("");
        txtLocation.setText("");

        category.setSelectedIndex(0);

        imageLabel.setIcon(null);

        imagePath = "";

    }

   

}
