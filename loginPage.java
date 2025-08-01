import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class loginPage {
    loginPage(){
        JFrame frame =new JFrame("Login Page");
        frame.setSize(600,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.WHITE);
        frame.setLocation(300,40);
        frame.setResizable(false);

        ImageIcon icon = new ImageIcon("logo.jpg");
        Image image= icon.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon logo=new ImageIcon(image);

        Border border=BorderFactory.createLineBorder(Color.BLACK,3);



        JLabel BankManagement =new JLabel();
        BankManagement.setText("Bank Management");
        BankManagement.setForeground(Color.BLACK);
        BankManagement.setBounds(200,50,300,100);
        BankManagement.setFont(new Font("my boli",Font.BOLD,30));


        JLabel cardNo=new JLabel();
        cardNo.setText("Card Number");
        cardNo.setBounds(150,160,100,50);

        JTextField Cardtext=new JTextField();
        Cardtext.setBounds(250,160,200,50);

        JLabel pinNo=new JLabel();
        pinNo.setText("pin number");
        pinNo.setBounds(150,220,100,50);

        JPasswordField Pintext =new JPasswordField();
        Pintext.setBounds(250,220,200,50);


        JLabel label=new JLabel();
        label.setBounds(50,50,100,100);
        label.setIcon(logo);


        JButton login=new JButton("Login");
        login.setBounds(180,300,100,50);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.setBorder(border);
        login.setFocusable(false);
        login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==login){
                    frame.dispose();
                    Atm a=new Atm();
                }
            }
        });

        JButton clear=new JButton("clear");
        clear.setBounds(320,300,100,50);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setBorder(border);
        clear.setFocusable(false);
        clear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==clear){
                    Cardtext.setText("");
                    Pintext.setText("");
                }

            }
        });

        JButton signup=new JButton("Sign'up");
        signup.setBounds(180,360,240,50);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.setBorder(border);
        signup.setFocusable(false);
        signup.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==signup){

                    Signuppage signuppage=new Signuppage();
                    frame.dispose();
                }

            }
        });


        frame.add(label);
        frame.add(BankManagement);
        frame.add(cardNo);
        frame.add(pinNo);
        frame.add(Cardtext);
        frame.add(Pintext);
        frame.add(login);
        frame.add(clear);
        frame.add(signup);


        frame.setVisible(true);

    }
    public static void main(String[] args) {
        loginPage p=new loginPage();
    }
}
