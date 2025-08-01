import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BalanceCheck {
    BalanceCheck(){
        JFrame frame =new JFrame();


        JButton back=new JButton("Back");
        back.setBounds(180,300,150,30);
        back.setFocusable(false);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==back){
                    Atm atm=new Atm();
                    frame.dispose();
                }
            }
        });



        JLabel accountNumber=new JLabel("Account number");
        accountNumber.setBackground(Color.white);
        accountNumber.setForeground(Color.WHITE);
        accountNumber.setBounds(190,220,150,30);

        JTextField accountText =new JTextField();
        accountText.setBounds(330,220,150,30);
        accountText.setBackground(Color.BLACK);
        accountText.setForeground(Color.white);

        JButton submit=new JButton("submit");
        submit.setBounds(350,300,150,30);
        submit.setForeground(Color.white);
        submit.setBackground(Color.BLACK);
        submit.setFocusable(false);



        ImageIcon icon =new ImageIcon("atm.jpg");
        Image logo=icon.getImage().getScaledInstance(900,1000, Image.SCALE_DEFAULT);
        ImageIcon imageIcon=new ImageIcon(logo);


        JLabel label=new JLabel();
        label.setIcon(imageIcon);
        label.setBounds(0,0,600,600);

        frame.add(label);
        label.add(back);
        label.add(accountNumber);
        label.add(accountText);
        label.add(submit);


        frame.setSize(600,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocation(500,150);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
