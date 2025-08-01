import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
//import  com.toedter.calendar.JCalendar;
import com.toedter.calendar.JDateChooser;


public class Signuppage {
    JFrame frame;
    JLabel formNo,personalDetails,name,fname,gender,dob,address,state,city,pincode,email,phoneNO,merital;
    JTextField nameTextField,fnameTextField,addressTextField,stateTextField,cityTextField,pincodeTextField,emailTextField,phoneTextField;
    JDateChooser dateChooser;
    JRadioButton male,female,other;
    JRadioButton Married,unmarried;
    long random;



    Signuppage() {
        frame = new JFrame("Sign'up");

        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 900) + 1000);

         formNo = new JLabel("Application form no :" + random);
        formNo.setBounds(120, 20, 400, 30);
        formNo.setFont(new Font("my boli", Font.BOLD, 30));

         personalDetails = new JLabel("page 1 : personal details");
        personalDetails.setBounds(180, 60, 400, 30);
        personalDetails.setFont(new Font("my boli", Font.BOLD, 15));

         name = new JLabel("Name :");
        name.setBounds(100, 100, 100, 30);
        name.setFont(new Font("my boli", Font.BOLD, 20));

         nameTextField = new JTextField();
        nameTextField.setFont(new Font("my boli", Font.BOLD, 15));
        nameTextField.setBounds(260, 100, 300, 30);
        frame.add(nameTextField);

         fname = new JLabel("Father Name :");
        fname.setBounds(100, 140, 150, 30);
        fname.setFont(new Font("my boli", Font.BOLD, 20));

         fnameTextField = new JTextField();
        fnameTextField.setFont(new Font("my boli", Font.BOLD, 15));
        fnameTextField.setBounds(260, 140, 300, 30);
        frame.add(fnameTextField);

        dob = new JLabel("date of berth :");
        dob.setBounds(100, 180, 150, 30);
        dob.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(260, 180, 300, 30);
        frame.add(dateChooser);


         gender = new JLabel("Gender :");
        gender.setBounds(100, 220, 150, 30);
        gender.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(gender);

         male = new JRadioButton("male");
        male.setBounds(260, 220, 100, 30);
        male.setBackground(Color.white);
        male.setFocusable(false);
        frame.add(male);

         female = new JRadioButton("female");
        female.setBounds(360, 220, 100, 30);
        female.setBackground(Color.white);
        female.setFocusable(false);
        frame.add(female);

        other = new JRadioButton("other");
        other.setBounds(460, 220, 100, 30);
        other.setBackground(Color.white);
        other.setFocusable(false);
        frame.add(other);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);
        group.add(other);


         email = new JLabel("email :");
        email.setBounds(100, 260, 150, 30);
        email.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(email);

         emailTextField = new JTextField();
        emailTextField.setFont(new Font("my boli", Font.BOLD, 15));
        emailTextField.setBounds(260, 260, 300, 30);
        frame.add(emailTextField);


         phoneNO = new JLabel("Phone No:");
        phoneNO.setBounds(100, 300, 150, 30);
        phoneNO.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(phoneNO);

        phoneTextField = new JTextField();
        phoneTextField.setFont(new Font("my boli", Font.BOLD, 15));
        phoneTextField.setBounds(260, 300, 300, 30);
        frame.add(phoneTextField);


        merital = new JLabel("merital status:");
        merital.setBounds(100, 340, 150, 30);
        merital.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(merital);

         Married = new JRadioButton("Married");
        Married.setBounds(260, 340, 100, 30);
        Married.setBackground(Color.white);
        Married.setFocusable(false);
        frame.add(Married);

         unmarried = new JRadioButton("unmarried");
        unmarried.setBounds(360, 340, 100, 30);
        unmarried.setBackground(Color.white);
        unmarried.setFocusable(false);
        frame.add(unmarried);

        ButtonGroup groupp = new ButtonGroup();
        groupp.add(Married);
        groupp.add(unmarried);


        address = new JLabel("address :");
        address.setBounds(100, 380, 150, 30);
        address.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(address);

         addressTextField = new JTextField();
        addressTextField.setFont(new Font("my boli", Font.BOLD, 15));
        addressTextField.setBounds(260, 380, 300, 30);
        frame.add(addressTextField);

         city = new JLabel("city :");
        city.setBounds(100, 420, 150, 30);
        city.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(city);

         cityTextField = new JTextField();
        cityTextField.setFont(new Font("my boli", Font.BOLD, 15));
        cityTextField.setBounds(260, 420, 300, 30);
        frame.add(cityTextField);

        state = new JLabel("state :");
        state.setBounds(100, 460, 150, 30);
        state.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(state);

        stateTextField = new JTextField();
        stateTextField.setFont(new Font("my boli", Font.BOLD, 15));
        stateTextField.setBounds(260, 460, 300, 30);
        frame.add(stateTextField);

         pincode = new JLabel("pincode :");
        pincode.setBounds(100, 500, 150, 30);
        pincode.setFont(new Font("my boli", Font.BOLD, 20));
        frame.add(pincode);

         pincodeTextField = new JTextField();
        pincodeTextField.setFont(new Font("my boli", Font.BOLD, 15));
        pincodeTextField.setBounds(260, 500, 300, 30);
        frame.add(pincodeTextField);


        JButton back = new JButton("back");
        back.setBounds(370, 550, 100, 30);
        back.setForeground(Color.BLACK);
        back.setBackground(new Color(76, 223, 205, 255));
        back.setFocusable(false);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage l=new loginPage();
                frame.dispose();
            }
        });
        frame.add(back);

        JButton submit = new JButton("submit");
        submit.setBounds(260, 550, 100, 30);
        submit.setForeground(Color.BLACK);
        submit.setBackground(new Color(76, 223, 205, 255));
        submit.setFocusable(false);
        frame.add(submit);
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == submit) {
                    String name=nameTextField.getText();
                    String father_name=fnameTextField.getText();
                    String address=addressTextField.getText();
                    String city=cityTextField.getText();
                    String state=stateTextField.getText();
                    String pincode=pincodeTextField.getText();
                    String email=emailTextField.getText();
                    String phoneNo=phoneTextField.getText();
                    String dob= ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
                    String merital=null;
                    if(male.isSelected()){
                        merital="married";
                    }else if (female.isSelected()){
                        merital="unmarried";
                    }

                    String gender=null;
                    if (male.isSelected()){
                        gender="male";
                    } else if (female.isSelected()) {
                        gender="unmarried";
                    } else if (other.isSelected()) {
                        gender="other";
                    }


                    try {
                        if(name.equals("")){
                            JOptionPane.showMessageDialog(null,"Name is required");
                        }else {
                            Conn conn=new Conn();
                            String query="INSERT INTO signup(formNo, name, father_name, address, city, state, pincode, email, phoneNo, dob, merital, gender) " +
                                    "VALUES ('"+formNo+"', '"+name+"', '"+father_name+"', '"+address+"', '"+city+"', '"+state+"', '"+pincode+"', '"+email+"', '"+phoneNo+"', '"+dob+"', '"+merital+"', '"+gender+"')";


                            conn.s.executeUpdate(query);
                        }

                    }catch (Exception e1){
                        System.out.println(e1);
                    }


                    Page2 page2 = new Page2();
                    frame.dispose();
                }
            }
        });



        frame.setSize(600, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setLocation(300, 50);
        frame.getContentPane().setBackground(Color.WHITE);
        frame.setResizable(false);


        frame.add(formNo);
        frame.add(personalDetails);
        frame.add(name);
        frame.add(fname);


        frame.setVisible(true);

    }
}
