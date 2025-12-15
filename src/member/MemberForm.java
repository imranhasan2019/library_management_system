package librarymanagement.member;
import librarymanagement.db.DBConnection;
import javax.swing.*; import java.sql.*;


public class MemberForm extends JFrame {
JTextField n=new JTextField(), e=new JTextField(), c=new JTextField(); JButton add=new JButton("Add");
public MemberForm(){
setTitle("Member"); setSize(320,230); setLayout(null);
add(new JLabel("Name")).setBounds(20,20,80,25); n.setBounds(120,20,160,25);
add(new JLabel("Email")).setBounds(20,60,80,25); e.setBounds(120,60,160,25);
add(new JLabel("Contact")).setBounds(20,100,80,25); c.setBounds(120,100,160,25);
add(add).setBounds(120,140,80,30);
add(n); add(e); add(c); setLocationRelativeTo(null);
add.addActionListener(x->save());
}
void save(){
try{ Connection con=DBConnection.getConnection();
PreparedStatement ps=con.prepareStatement(
"INSERT INTO member(Name,Email,Contact) VALUES(?,?,?)"
);
ps.setString(1,n.getText()); ps.setString(2,e.getText()); ps.setString(3,c.getText());
ps.executeUpdate(); JOptionPane.showMessageDialog(this,"Saved");
}catch(Exception ex){ JOptionPane.showMessageDialog(this,ex); }
}
}