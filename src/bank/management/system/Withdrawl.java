package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {

    String pin;

    JTextField textField;

    JButton b1, b2;

    Withdrawl(String pin) {

        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1550, 830);
        add(image);

        JLabel l1 = new JLabel("MAXIMUM WITHDRAWL IS RS. 10,000");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(460, 180, 700, 35);
        image.add(l1);

        JLabel l2 = new JLabel("PLEASE ENTER YOUR AMOUNT");
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(460, 220, 400, 35);
        image.add(l2);

        textField = new JTextField();
        textField.setBackground(new Color(65, 125, 128));
        textField.setForeground(Color.WHITE);
        textField.setFont(new Font("Raleway", Font.BOLD, 22));
        textField.setBounds(460, 260, 320, 25);
        image.add(textField);

        b1 = new JButton("WITHDRAWL");
        b1.setBounds(700, 362, 150, 35);
        b1.setBackground(new Color(65, 125, 128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        image.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(700, 406, 150, 35);
        b2.setBackground(new Color(65, 125, 128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        image.add(b2);


        setLayout(null);
        setSize(1550, 1000);
        setLocation(0, 0);
        setUndecorated(true);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String amount = textField.getText();
        Date date = new Date();

        try {

            if(e.getSource() == b1) {

                if(textField.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter the Amount you want withdrawl");
                } else {
                    db_Conn c = new db_Conn();
                    ResultSet resultSet = c.statement.executeQuery("select * from Bank where pin = '"+pin+"'");
                    int balance = 0;
                    while(resultSet.next()) {
                        if(resultSet.getString("type").equals("Deposit")){
                            balance += Integer.parseInt(resultSet.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(resultSet.getString("amount"));
                        }
                    }

                    if(balance < Integer.parseInt(amount) || Integer.parseInt(amount) > 10000) {
                        JOptionPane.showMessageDialog(null, "InSuffient Balance");
                        return;
                    }

                    String q = "insert into Bank Values('"+pin+"', '"+date+"', 'Withdrawl', '"+amount+"')";
                    c.statement.executeUpdate(q);
                    JOptionPane.showMessageDialog(null, "Rs. "+amount+" Debited Successfully");
                    new main_Class(pin);
                    setVisible(false);
                }

            } else if(e.getSource() == b2){
                new main_Class(pin);
                setVisible(false);

            }

        } catch (Exception E) {
            E.printStackTrace();

        }
    }

    public static void main(String[] args) {
        new Withdrawl("");
    }

}
