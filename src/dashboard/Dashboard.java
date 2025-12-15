package librarymanagement.dashboard;

import librarymanagement.book.BookForm;
import librarymanagement.member.MemberForm;
import librarymanagement.issue.IssueReturnForm;
import javax.swing.*;

public class Dashboard extends JFrame {
    public Dashboard() {
        setTitle("Dashboard");
        setSize(300,250);
        setLayout(null);

        JButton b1=new JButton("Books");
        JButton b2=new JButton("Members");
        JButton b3=new JButton("Issue");

        b1.setBounds(70,30,150,30);
        b2.setBounds(70,80,150,30);
        b3.setBounds(70,130,150,30);

        add(b1); add(b2); add(b3);

        b1.addActionListener(e-> new BookForm().setVisible(true));
        b2.addActionListener(e-> new MemberForm().setVisible(true));
        b3.addActionListener(e-> new IssueReturnForm().setVisible(true));

        setLocationRelativeTo(null);
    }
}
