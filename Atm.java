import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Atm {
    JFrame frame;
    JLabel label;
    JButton cashWithdrawal,deposit,pinChange,balanceCheck,back;

    Atm(){
        frame=new JFrame("ATM");
       ImageIcon icon =new ImageIcon("atm.jpg");
       Image logo=icon.getImage().getScaledInstance(900,1000, Image.SCALE_DEFAULT);
       ImageIcon imageIcon=new ImageIcon(logo);


       label=new JLabel();
       label.setIcon(imageIcon);
       label.setBounds(0,0,600,600);

       cashWithdrawal=new JButton("cash withdrawal");
       cashWithdrawal.setBounds(170,200,150,30);
       cashWithdrawal.setFocusable(false);
       cashWithdrawal.setBackground(Color.BLACK);
       cashWithdrawal.setForeground(Color.WHITE);
       cashWithdrawal.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               if(e.getSource()==cashWithdrawal){
                   CashWithdrawal cashWithdrawal1=new CashWithdrawal();
                   frame.dispose();
               }
           }
       });

       deposit=new JButton("Deposit");
       deposit.setBounds(350,200,150,30);
       deposit.setFocusable(false);
       deposit.setBackground(Color.BLACK);
       deposit.setForeground(Color.WHITE);
       deposit.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               if(e.getSource()==deposit){
                   Deposit deposit1=new Deposit();
                   frame.dispose();
               }
           }
       });

       pinChange=new JButton("Pin Change");
       pinChange.setBounds(170,250,150,30);
        pinChange.setFocusable(false);
        pinChange.setBackground(Color.BLACK);
        pinChange.setForeground(Color.WHITE);
        pinChange.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==pinChange){
                    PinChange pinChange1=new PinChange();
                    frame.dispose();
                }
            }
        });

       balanceCheck=new JButton("Balance check");
        balanceCheck.setBounds(350,250,150,30);
        balanceCheck.setFocusable(false);
        balanceCheck.setBackground(Color.BLACK);
        balanceCheck.setForeground(Color.WHITE);
        balanceCheck.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==balanceCheck){
                    BalanceCheck balanceCheck1=new BalanceCheck();
                    frame.dispose();
                }
            }
        });



        back=new JButton("back");
        back.setBounds(250,300,150,30);
        back.setFocusable(false);
        back.setBackground(Color.BLACK);
        label.setOpaque(true);
        back.setForeground(Color.WHITE);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==back){

                    loginPage loginpage=new loginPage();
                    frame.dispose();
                }
            }
        });





       frame.add(label);
       label.add(cashWithdrawal);
       label.add(deposit);
       label.add(pinChange);
       label.add(balanceCheck);
       label.add(back);


        frame.setSize(600,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocation(500,150);
        frame.setLayout(null);
        frame.setVisible(true);

    }
}
