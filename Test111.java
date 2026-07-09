import javax.swing.*;

import java.awt.*;

import java.awt.event.*;

import javax.swing.BorderFactory.*;



public class Dp {

public static void main(String[] args){



JFrame frame = new JFrame();

frame.setSize(700,500);

frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

frame.setTitle("Student DP");



JPanel panel = new JPanel();

panel.setLayout(null);

JLabel label1 = new JLabel("Enter Student Number: ");

label1.setBounds(10,10,150,20);

JLabel label2 = new JLabel("Enter Test One: ");

label2.setBounds(10,60,150,20);

JLabel label3 = new JLabel("Enter Test Two: ");

label3.setBounds(10,110,150,20);

JLabel label4 = new JLabel("Enter Test Three: ");

label4.setBounds(10,160,150,20);

JLabel label5 = new JLabel("Enter Test Four: ");

label5.setBounds(10,210,150,20);



JTextField field1 = new JTextField();

field1.setBounds(10,10,150,20);

JTextField field2 = new JTextField();

field2.setBounds(190,60,150,20);

JTextField field3 = new JTextField();

field3.setBounds(190,110,150,20);

JTextField field4 = new JTextField();

field4.setBounds(190,160,150,20);

JTextField field5 = new JTextField();

field5.setBounds(190,210,150,20);



JTextArea list = new JTextArea();

JScrollPane scroll = new JScrollPane(list);

scroll.setBounds(10,260,200,150);

list.addBorderFactory.createBorderLine(Color,red);



JButton butt1 = new JButton("Calculate DP");

butt1.setBounds(10,500,200,30);

JButton butt2 = new JButton("Clear Records");

butt2.setBounds(300,500,200,30);



panel.add(label1);

panel.add(label2);

panel.add(label3);

panel.add(label4);

panel.add(label5);

panel.add(field1);

panel.add(field2);

panel.add(field3);

panel.add(field4);

panel.add(field5);

panel.add(scroll);

panel.add(butt1);

panel.add( butt2);





frame.add(panel);

frame.setVisible(true);



int test1,test2,test3,test4, total, average;

String studNumber, dp;

butt1.addActionListener(new ActionListener(){

public void actionPerformed (ActionEvent e){



try{

studNumber = field1.getText();

test1=Integer.parseInt(field2.getText());

test2=Integer.parseInt(field3.getText());

test3=Integer.parseInt(field4.getText());

test4=Integer.parseInt(field5.getText());

total = test1+ test2 + test3 + test4;

average= total / 4;

dp = list.getText() + " " + studNumber + ", " + average + "%\n";

list.setText(dp);

}

catch (Exception e){

JOptionPane.showMessageDialog(null,"Invalid details!!");

}

}

});

butt2.addActionListener(new ActionListener(){

public void actionPerformed (ActionEvent e){

list.setText(" ");

field1.setText(" ");

field2.setText(" ");

field3.setText(" ");

field4.setText(" ");

field5.setText(" ");

}

});



}

}
