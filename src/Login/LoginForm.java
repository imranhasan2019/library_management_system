package librarymanagement.login;

import java.awt.HeadlessException;
import librarymanagement.db.DBConnection;
import librarymanagement.dashboard.Dashboard;
import java.sql.*;
import javax.swing.*;

public class LoginForm extends JFrame {

    JTextField email = new JTextField();
    JPasswordField pass = new JPasswordField();
    JButton btn = new JButton("Login");

    public LoginForm() {
        setTitle("Login");
        setSize(300,200);
        setLayout(null);

        add(new JLabel("Email")).setBounds(20,20,80,25);
        email.setBounds(100,20,150,25); add(email);

        add(new JLabel("Password")).setBounds(20,60,80,25);
        pass.setBounds(100,60,150,25); add(pass);

        btn.setBounds(100,100,80,30); add(btn);
        btn.addActionListener(e -> login());

        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void login() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM admin WHERE Email=? AND Password=?"
            );
            ps.setString(1, email.getText());
            ps.setString(2, new String(pass.getPassword()));
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                new Dashboard().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login");
            }
        } catch(HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(this,e);
        }
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}
