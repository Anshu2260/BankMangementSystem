import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CashWithdrawal {
   CashWithdrawal(){
       JFrame frame = new JFrame();
       JLabel label=new JLabel();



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



       JLabel amount=new JLabel("Enter amount");
       amount.setBackground(Color.white);
       amount.setForeground(Color.WHITE);
       amount.setBounds(190,220,150,30);

       JTextField amountText=new JTextField();
       amountText.setBounds(330,220,150,30);
       amountText.setBackground(Color.BLACK);
       amountText.setForeground(Color.white);

       JButton withdrawal=new JButton("withdrawal");
       withdrawal.setBounds(350,300,150,30);
       withdrawal.setForeground(Color.white);
       withdrawal.setBackground(Color.BLACK);
       withdrawal.setFocusable(false);





       ImageIcon icon =new ImageIcon("atm.jpg");
       Image logo=icon.getImage().getScaledInstance(900,1000, Image.SCALE_DEFAULT);
       ImageIcon imageIcon=new ImageIcon(logo);


       label=new JLabel();
       label.setIcon(imageIcon);
       label.setBounds(0,0,600,600);



       frame.add(label);
       label.add(back);
       label.add(withdrawal);
       label.add(amount);
       label.add(amountText);

       frame.setSize(600,600);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setResizable(false);
       frame.setLocation(500,150);
       frame.setLayout(null);
       frame.setVisible(true);

   }

}
