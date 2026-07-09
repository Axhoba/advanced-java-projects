import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Calculator{
public static void main(String[] args){

JFrame frame = new JFrame();
frame.setSize(350,350);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLayout(new BoxLayout(frame.getContentPane(),BoxLayout.Y_AXIS));
frame.setTitle("Thee Calculator");

JPanel panel = new JPanel();
panel.setLayout(null);
JTextField field = new JTextField();
field.setBounds(0,0,335,100);

panel.add(field);

JPanel panel1= new JPanel();
panel1.setLayout(new GridLayout(4,3));
JButton clear = new JButton("Clear");
JButton division = new JButton("/");
JButton multiply = new JButton("X");
JButton seven = new JButton("7");
JButton eight = new JButton("8");
JButton nine = new JButton("9");
JButton subtraction = new JButton("-");
JButton four = new JButton("4");
JButton five = new JButton("5");
JButton six = new JButton("6");
JButton addition = new JButton("+");
JButton one = new JButton("1");
JButton two = new JButton("2");
JButton three = new JButton("3");
JButton zero = new JButton("0");
JButton equals = new JButton("=");

panel1.add(clear);
panel1.add(division);
panel1.add(multiply);
panel1.add(seven);
panel1.add(eight);
panel1.add(nine);
panel1.add(subtraction);
panel1.add(four);
panel1.add(five);
panel1.add(six);
panel1.add(addition);
panel1.add(one);
panel1.add(two);
panel1.add(three);
panel1.add(zero);
panel1.add(equals);

frame.add(panel);
frame.add(panel1);
frame.setVisible(true);

ActionListener buttonListener = new ActionListener(){
	String str,x,y;
	int n2,num;
public void actionPerformed(ActionEvent e){
	Object butt = e.getSource();
	
	if(butt==one){
	str=field.getText();
	field.setText(str + "1");
	}
	if(butt==two){
	str=field.getText();
	field.setText(str + "2");
	}
	if(butt==three){
	str=field.getText();
	field.setText(str + "3");
	}
	if(butt==four){
	str=field.getText();
	field.setText(str + "4");
	}
	if(butt==five){
	str=field.getText();
	field.setText(str + "5");
	}
	if(butt==six){
	str=field.getText();
	field.setText(str + "6");
	}
	if(butt==seven){
	str=field.getText();
	field.setText(str + "7");
	}
	if(butt==eight){
	str=field.getText();
	field.setText(str + "8");
	}
	if(butt==nine){
	str=field.getText();
	field.setText(str + "9");
	}
	if(butt==zero){
	str=field.getText();
	field.setText(str + "0");
	}
	
	if (butt==division){
	x=field.getText();
	field.setText(" ");
	n2=1;
	}
	if (butt==addition){
	x=field.getText();
	field.setText(" ");
	n2=2;
	}
	if (butt==subtraction){
	x=field.getText();
	field.setText(" ");
	n2=3;
	}
	if (butt==multiply){
	x=field.getText();
	field.setText(" ");
	n2=4;
	}

	if(butt==equals){
	y=field.getText();
	if(n2==1){
	num=Integer.parseInt(x)/Integer.parseInt(y);
	field.setText(""+ num);
	}
	if(n2==2){
	num=Integer.parseInt(x)+Integer.parseInt(y);
	field.setText(""+num);
	}
	if(n2==3){
	num=Integer.parseInt(x)-Integer.parseInt(y);
	field.setText(""+num);
	}
	if(n2==4){
	num=Integer.parseInt(x)*Integer.parseInt(y);
	field.setText(""+num);
	}
	}
	if (butt==clear){
	field.setText("");
	}
}};

one.addActionListener(buttonListener);
two.addActionListener(buttonListener);
three.addActionListener(buttonListener);
four.addActionListener(buttonListener);
five.addActionListener(buttonListener);
six.addActionListener(buttonListener);
seven.addActionListener(buttonListener);
eight.addActionListener(buttonListener);
nine.addActionListener(buttonListener);
zero.addActionListener(buttonListener);

division.addActionListener(buttonListener);
addition.addActionListener(buttonListener);
subtraction.addActionListener(buttonListener);
multiply.addActionListener(buttonListener);
equals.addActionListener(buttonListener);
clear.addActionListener(buttonListener);
}
}