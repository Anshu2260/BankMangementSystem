import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Page2 {
    Page2(){

        JFrame frame=new JFrame("Sign'up");

        Random ran=new Random();
        long random=Math.abs((ran.nextLong()%900)+1000);

        JLabel formNo=new JLabel("Application form no :"+random);
        formNo.setBounds(120,20,400,30);
        formNo.setFont(new Font("my boli",Font.BOLD,30));

        JLabel personalDetails=new JLabel("page 1 : personal details");
        personalDetails.setBounds(180,60,400,30);
        personalDetails.setFont(new Font("my boli",Font.BOLD,15));

        JLabel name=new JLabel("Name :");
        name.setBounds(100,100,100,30);
        name.setFont(new Font("my boli",Font.BOLD,20));

        JTextField nameTextField =new JTextField();
        nameTextField.setFont(new Font("my boli",Font.BOLD,15));
        nameTextField.setBounds(260,100,300,30);
        frame.add(nameTextField);

        JLabel fname =new JLabel("Father Name :");
        fname.setBounds(100,140,150,30);
        fname.setFont(new Font("my boli",Font.BOLD,20));

        JTextField fnameTextField =new JTextField();
        fnameTextField.setFont(new Font("my boli",Font.BOLD,15));
        fnameTextField.setBounds(260,140,300,30);
        frame.add(fnameTextField);

        JLabel dob =new JLabel("date of berth :");
        dob.setBounds(100,180,150,30);
        dob.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(dob);

        JDateChooser dateChooser=new JDateChooser();
        dateChooser.setBounds(260,180,300,30);
        frame.add(dateChooser);


        JLabel gender=new JLabel("Gender :");
        gender.setBounds(100,220,150,30);
        gender.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(gender);

        JRadioButton male=new JRadioButton("male");
        male.setBounds(260,220,100,30);
        male.setBackground(Color.white);
        male.setFocusable(false);
        frame.add(male);

        JRadioButton female=new JRadioButton("female");
        female.setBounds(360,220,100,30);
        female.setBackground(Color.white);
        female.setFocusable(false);
        frame.add(female);

        JRadioButton other=new JRadioButton("other");
        other.setBounds(460,220,100,30);
        other.setBackground(Color.white);
        other.setFocusable(false);
        frame.add(other);

        ButtonGroup group=new ButtonGroup();
        group.add(male);
        group.add(female);
        group.add(other);


        JLabel email=new JLabel("email :");
        email.setBounds(100,260,150,30);
        email.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(email);

        JTextField emailTextField =new JTextField();
        emailTextField.setFont(new Font("my boli",Font.BOLD,15));
        emailTextField.setBounds(260,260,300,30);
        frame.add(emailTextField);


        JLabel phoneNO=new JLabel("Phone No:");
        phoneNO.setBounds(100,300,150,30);
        phoneNO.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(phoneNO);

        JTextField phoneTextField =new JTextField();
        phoneTextField.setFont(new Font("my boli",Font.BOLD,15));
        phoneTextField.setBounds(260,300,300,30);
        frame.add(phoneTextField);


        JLabel merital=new JLabel("merital status:");
        merital.setBounds(100,340,150,30);
        merital.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(merital);

        JRadioButton Married=new JRadioButton("Married");
        Married.setBounds(260,340,100,30);
        Married.setBackground(Color.white);
        Married.setFocusable(false);
        frame.add(Married);

        JRadioButton unmarried=new JRadioButton("unmarried");
        unmarried.setBounds(360,340,100,30);
        unmarried.setBackground(Color.white);
        unmarried.setFocusable(false);
        frame.add(unmarried);

        ButtonGroup groupp=new ButtonGroup();
        groupp.add(Married);
        groupp.add(unmarried);




        JLabel address=new JLabel("address :");
        address.setBounds(100,380,150,30);
        address.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(address);

        JTextField addressTextField =new JTextField();
        addressTextField.setFont(new Font("my boli",Font.BOLD,15));
        addressTextField.setBounds(260,380,300,30);
        frame.add(addressTextField);

        JLabel city=new JLabel("city :");
        city.setBounds(100,420,150,30);
        city.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(city);

        JTextField cityTextField =new JTextField();
        cityTextField.setFont(new Font("my boli",Font.BOLD,15));
        cityTextField.setBounds(260,420,300,30);
        frame.add(cityTextField);

        JLabel state =new JLabel("state :");
        state.setBounds(100,460,150,30);
        state.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(state);

        JTextField stateTextField =new JTextField();
        stateTextField.setFont(new Font("my boli",Font.BOLD,15));
        stateTextField.setBounds(260,460,300,30);
        frame.add(stateTextField);

        JLabel pincode=new JLabel("pincode :");
        pincode.setBounds(100,500,150,30);
        pincode.setFont(new Font("my boli",Font.BOLD,20));
        frame.add(pincode);

        JTextField pincodeTextField =new JTextField();
        pincodeTextField.setFont(new Font("my boli",Font.BOLD,15));
        pincodeTextField.setBounds(260,500,300,30);
        frame.add(pincodeTextField);


        JButton submit =new JButton("submit");
        submit.setBounds(260,550,100,30);
        submit.setForeground(Color.BLACK);
        submit.setBackground(new Color(76, 223, 205, 255));
        submit.setFocusable(false);






        frame.setSize(600,650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setLocation(300,50);
        frame.getContentPane().setBackground(Color.WHITE);
        frame.setResizable(false);


        frame.add(formNo);
        frame.add(personalDetails);
        frame.add(name);
        frame.add(fname);



        frame.setVisible(true);
    }
}
