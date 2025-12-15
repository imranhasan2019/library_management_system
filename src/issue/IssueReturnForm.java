package librarymanagement.issue;
import librarymanagement.db.DBConnection;
import javax.swing.*; import java.sql.*; import java.time.*;


public class IssueReturnForm extends JFrame {
JTextField bid=new JTextField(), mid=new JTextField(); JButton issue=new JButton("Issue");
public IssueReturnForm(){
setTitle("Issue"); setSize(300,200); setLayout(null);
add(new JLabel("BookID")).setBounds(20,30,80,25); bid.setBounds(120,30,120,25);
add(new JLabel("MemberID")).setBounds(20,70,80,25); mid.setBounds(120,70,120,25);
add(issue).setBounds(120,110,80,30);
add(bid); add(mid); setLocationRelativeTo(null);
issue.addActionListener(e->issueBook());
}
void issueBook(){
try{ Connection con=DBConnection.getConnection();
PreparedStatement ps=con.prepareStatement(
"INSERT INTO transaction(BookID,MemberID,IssueDate,DueDate,FineAmount) VALUES(?,?,?,?,0)"
);
LocalDate d=LocalDate.now();
ps.setInt(1,Integer.parseInt(bid.getText()));
ps.setInt(2,Integer.parseInt(mid.getText()));
ps.setDate(3,Date.valueOf(d));
ps.setDate(4,Date.valueOf(d.plusDays(7)));
ps.executeUpdate(); JOptionPane.showMessageDialog(this,"Issued");
}catch(Exception ex){ JOptionPane.showMessageDialog(this,ex); }
}
}