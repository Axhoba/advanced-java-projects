import java.awt.*;
import javax.swing.*;
import javax.swing.BorderFactory;

//Just a user interface with different components without listeners or functionality.
class Gui2 {

public static void main(String[] args) {

JFrame frame = new JFrame();
frame.setTitle("Hello Swing");
frame.setSize(800,700);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLayout(new BoxLayout(frame.getContentPane(),BoxLayout.Y_AXIS));
//frame.setResizable(false);

JPanel panel= new JPanel();
panel.setLayout(null);
panel.setBorder(BorderFactory.createTitledBorder("Name"));
JTextField name = new JTextField();
name.setBounds(90,20,100,20);
JLabel label1 = new JLabel("First name: ");
label1.setBounds(10,20,100,20);
JTextField surname = new JTextField();
surname.setBounds(330,20,100,20);
JLabel label2 = new JLabel("Last name: ");
label2.setBounds(250,20,100,20);
JTextField title = new JTextField();
title.setBounds(90,45,100,20);
JLabel label3 = new JLabel("Title: ");
label3.setBounds(10,45,100,20);
JTextField nickname = new JTextField();
nickname.setBounds(330,45,100,20);
JLabel label4 = new JLabel("Nickname: ");
label4.setBounds(250,45,100,20);

JLabel label5 = new JLabel("Format: ");
label5.setBounds(10,75,100,20);
String[] combos = {"Item 1", "Item 2", "Item 3", "Item 4"};
JComboBox items = new JComboBox(combos);
items.setBounds(90,75,350,20);


JPanel panel1= new JPanel();
panel1.setLayout(null);
panel1.setBorder(BorderFactory.createTitledBorder("Email"));
JTextField email = new JTextField();
email.setBounds(120,20,300,25);
JLabel labels1 = new JLabel("E-mail Address: ");
labels1.setBounds(20,20,100,25);
JButton butto1 = new JButton("Add");
butto1.setBounds(438,20,100,25);

String[] items1 = {"Item 1", "Item 2", "Item 3", "Item 4", "Item 5", "Item 6", "Item 7", "Item 8"};
JList<String> list = new JList<>(items1);
JScrollPane scrollPane = new JScrollPane(list);
scrollPane.setBounds(20,60,400,95);
JButton butto2 = new JButton("Edit");
butto2.setBounds(438,50,100,25);
JButton butto3 = new JButton("Remove");
butto3.setBounds(438,80,100,25);
JButton butto4 = new JButton("As Default");
butto4.setBounds(438,110,100,25);
JLabel labels2 = new JLabel("Mail Format: ");
labels2.setBounds(20,160,100,25);

ButtonGroup radiogrp = new ButtonGroup();
JRadioButton html = new JRadioButton("HTML");
html.setBounds(30,180,100,20);
JRadioButton plaintext = new JRadioButton("Plain Text");
plaintext.setBounds(150,180,120,20);
JRadioButton custom = new JRadioButton("Custom");
custom.setBounds(270,180,140,20);
radiogrp.add(html);
radiogrp.add(plaintext);
radiogrp.add(custom);

JPanel panel2 = new JPanel();
JButton butt1 = new JButton("OK");
JButton butt2 = new JButton("Cancel");
panel2.setLayout(new FlowLayout(FlowLayout.RIGHT));

//315776032765
//VS4xvT

panel.add(label1);
panel.add(name);
panel.add(label2);
panel.add(surname);
panel.add(label3);
panel.add(title);
panel.add(label4);
panel.add(nickname);
panel.add(label5);
panel.add(items);


panel1.add(labels1);
panel1.add(email);
panel1.add(butto1);
panel1.add(scrollPane);
panel1.add(butto2);
panel1.add(butto3);
panel1.add(butto4);
panel1.add(labels2);
panel1.add(html);
panel1.add(plaintext);
panel1.add(custom);

panel2.add(butt1);
panel2.add(butt2);


frame.add(panel);
frame.add(panel1);
frame.add(panel2);
frame.setVisible(true);
}
}
