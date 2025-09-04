package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class balance_Enquairy extends JFrame implements ActionListener {

    String pin;

    JLabel l1, l2;

    JButton b;

    balance_Enquairy(String pin) {

        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1550, 830);
        add(image);

        l1 = new JLabel("Your Current Balance is Rs ");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(430, 180, 700, 35);
        image.add(l1);

        l2 = new JLabel();
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(430, 220, 400, 35);
        image.add(l2);

        b = new JButton("BACK");
        b.setBounds(700, 406, 150, 35);
        b.setBackground(new Color(65, 125, 128));
        b.setForeground(Color.WHITE);
        b.addActionListener(this);
        image.add(b);

        int balance = 0;
        try {
            db_Conn c = new db_Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from Bank where pin = '"+pin+"'");
            while(resultSet.next()) {
                if(resultSet.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }

        } catch (Exception E) {
            E.printStackTrace();
        }

        l2.setText("" + balance);


        setLayout(null);
        setSize(1550, 1000);
        setLocation(0, 0);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b) {
            new main_Class(pin);
            setVisible(false);

            }
    }

    public static void main(String[] args) {
        new balance_Enquairy("");
    }
}
