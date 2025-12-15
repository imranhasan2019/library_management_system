package librarymanagement.book;

import librarymanagement.db.DBConnection;
import javax.swing.*;
import java.sql.*;

public class BookForm extends JFrame {

    JTextField t=new JTextField(), a=new JTextField(), i=new JTextField(), c=new JTextField();

    public BookForm() {
        setTitle("Book");
        setSize(350,260);
        setLayout(null);

        add(new JLabel("Title")).setBounds(20,20,80,25); t.setBounds(120,20,180,25);
        add(new JLabel("Author")).setBounds(20,60,80,25); a.setBounds(120,60,180,25);
        add(new JLabel("ISBN")).setBounds(20,100,80,25); i.setBounds(120,100,180,25);
        add(new JLabel("Copies")).setBounds(20,140,80,25); c.setBounds(120,140,180,25);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(120,180,80,30);

        add(t); add(a); add(i); add(c); add(addBtn);

        addBtn.addActionListener(e->save());
        setLocationRelativeTo(null);
    }

    void save() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
              "INSERT INTO book VALUES(null,?,?,?,?,?)"
            );
            ps.setString(1,t.getText());
            ps.setString(2,a.getText());
            ps.setString(3,i.getText());
            int cp=Integer.parseInt(c.getText());
            ps.setInt(4,cp);
            ps.setInt(5,cp);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this,"Book Added");
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,e);
        }
    }
}
