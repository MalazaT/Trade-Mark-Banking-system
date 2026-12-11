package gui;

import java.awt.*;
import javax.swing.*;

public class loginScreen extends JFrame {
    
    private JTextField txtEmail;
    private JPasswordField txtPin;

    private JButton btnLogin;
    private JButton btnRegister;

public loginScreen(){
    initializeUI();
}

    private void initializeUI(){

        setTitle("TradeMark Banking System");
        setSize(450,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel=new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.setLayout(new GridLayout(4,2,10,10));

        panel.add(new JLabel("Email:"));
        txtEmail= new JTextField();
        panel.add(txtEmail);

        panel.add(new JLabel("PIN:"));
        txtPin= new JPasswordField();
        panel.add(txtPin);

        btnLogin= new JButton("Login");
        panel.add(btnLogin);

        btnRegister= new JButton("Register");
        panel.add(btnRegister);

        add(panel);

        setVisible(true);

    }

}
