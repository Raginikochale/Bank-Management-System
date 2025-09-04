package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class mini_Statement extends JFrame implements ActionListener {

    JButton button;

    String pin;

    mini_Statement(String pin) {

        this.pin = pin;

        getContentPane().setBackground(new Color(255, 204, 204));
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);

        JLabel l1 = new JLabel("SBI Bank");
        l1.setFont(new Font("System", Font.BOLD, 15));
        l1.setBounds(150, 20, 200, 20);
        add(l1);

        JLabel l2 = new JLabel();
        l2.setBounds(20, 80, 300, 20);
        add(l2);

        JLabel l3 = new JLabel();
        l3.setBounds(20, 140, 400, 200);
        add(l3);

        JLabel l4 = new JLabel();
        l4.setBounds(20, 400, 300, 20);
        add(l4);

        try {

            db_Conn c = new db_Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from Login where pin = '"+pin+"' ");

            while (resultSet.next()) {
                l2.setText("Card Number: " + resultSet.getString("card_number").substring(0, 4) + "XXXXXXXX" + resultSet.getString("card_number").substring(12));
            }


        } catch (Exception E) {
            E.printStackTrace();

        }

        try {
            int balance = 0;
            db_Conn c = new db_Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from Bank where pin = '"+pin+"'");

            while(resultSet.next()) {

                l3.setText(l3.getText() + "<html>"+ resultSet.getString("d_date")+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("amount")+ "<br><br><html>");

                if(resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }

            l4.setText("Your Total Balance is Rs. "+balance);

        } catch (Exception E) {
            E.printStackTrace();

        }

        button = new JButton("Exit");
        button.setBounds(20, 500, 100, 25);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.addActionListener(this);
        add(button);

        setUndecorated(true);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);

    }

    public static void main(String[] args) {
        new mini_Statement("");

    }
}
