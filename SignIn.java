import java.awt.*;
import javax.swing.*;

public class SignIn{
public static void main(String[] args){

JFrame frame = new JFrame("Good morning");
frame.setSize(400,600);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLayout(new BoxLayout(frame.getContentPane(),BoxLayout.Y_AXIS));
//frame.setTitle("Good Morning People");

JPanel panel = new JPanel();
panel.setLayout(null);
JLabel text1 = new JLabel("Hello, I hope you'll enjoy our application!!");
text1.setBounds(90,5,300,30);
JLabel text2 = new JLabel("Username: ");
text2.setBounds(10,40,70,20);
JTextField field1 = new JTextField();
field1.setBounds(80,40,100,20);
JLabel text3 = new JLabel("Password: ");
text3.setBounds(10,80,70,20);
JPasswordField pass = new JPasswordField();
pass.setBounds(80,80,100,20);
JButton butt1 = new JButton("LOG IN");
butt1.setBounds(210,120,100,25);
JLabel text4 = new JLabel("If you haven't signed in, please do below  (^_^)");
text4.setBounds(90,200,400,50);

panel.add(text1);
panel.add(text2);
panel.add(field1);
panel.add(text3);
panel.add(pass);
panel.add(butt1);
panel.add(text4);

JPanel panel1 = new JPanel();
panel1.setLayout(null);
JLabel text5 = new JLabel("Name: ");
text5.setBounds(10,20,100,20);
JTextField field2 = new JTextField();
field2.setBounds(90,20,100,20);
JLabel text6 = new JLabel("Surname: ");
text6.setBounds(10,60,100,20);
JTextField field3 = new JTextField();
field3.setBounds(90,60,100,20);
JLabel text7 = new JLabel("Username: ");
text7.setBounds(10,100,100,20);
JTextField field4 = new JTextField();
field4.setBounds(90,100,100,20);
JLabel text8 = new JLabel("Password: ");
text8.setBounds(10,140,100,20);
JPasswordField pass1 = new JPasswordField();
pass1.setBounds(90,140,100,20);


JLabel text9 = new JLabel("Gender: ");
text9.setBounds(10,180,100,20);
ButtonGroup sex = new ButtonGroup();
JRadioButton male = new JRadioButton("Male");
male.setBounds(60,180,70,20);
JRadioButton female = new JRadioButton("Female");
female.setBounds(130,180,70,20);
JRadioButton other = new JRadioButton("Other");
other.setBounds(210,180,70,20);
JLabel text10 = new JLabel("Choose if you're a:");
text10.setBounds(10,210,130,25);
String[] type = {"Student","Lecturer", "Administartor", "Sponsor"};
JComboBox items = new JComboBox(type);
items.setBounds(130,210,150,25);
JButton signIn = new JButton("SIGN IN");
signIn.setBounds(210,250,100,25);

sex.add(male);
sex.add(female);
sex.add(other);

panel1.add(text5);
panel1.add(field2);
panel1.add(text6);
panel1.add(field3);
panel1.add(text7);
panel1.add(field4);
panel1.add(text8);
panel1.add(pass1);
panel1.add(text9);
panel1.add(male);
panel1.add(female);
panel1.add(other);
panel1.add(text10);
panel1.add(items);
panel1.add(signIn);

frame.add(panel);
frame.add(panel1);
frame.setVisible(true);

}}