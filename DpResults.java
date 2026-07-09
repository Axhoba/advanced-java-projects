import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.BorderFactory;

public class DpResults{
	public static void main(String[] args){
		
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(400,450);
		frame.setTitle("Student DP");
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		JLabel label1 = new JLabel("Enter Student Number: ");
		label1.setBounds(10,20,150,20);
		JTextField field1 = new JTextField();
		field1.setBounds(150,20,100,20);
		JLabel label2 = new JLabel("Enter Test 1: ");
		label2.setBounds(10,60,100,20);
		JTextField field2 = new JTextField();
		field2.setBounds(120,60,100,20);
		JLabel label3 = new JLabel("Enter Test 2: ");
		label3.setBounds(10,100,100,20);
		JTextField field3 = new JTextField();
		field3.setBounds(120,100,100,20);
		JLabel label4 = new JLabel("Enter Test 3: ");
		label4.setBounds(10,140,100,20);
		JTextField field4 = new JTextField();
		field4.setBounds(120,140,100,20);
		JLabel label5 = new JLabel("Enter Test 4: ");
		label5.setBounds(10,180,100,20);
		JTextField field5 = new JTextField();
		field5.setBounds(120,180,100,20);
		JButton dpButton = new JButton("Calculate the DP");
		dpButton.setBounds(100,220,150,30);
		JTextArea list = new JTextArea();
		JScrollPane scroll = new JScrollPane(list);
		scroll.setBounds(10,260,200,100);
		
		list.setBorder(BorderFactory.createLineBorder(Color.red));
		
		panel.add(label1);
		panel.add(field1);
		panel.add(label2);
		panel.add(field2);
		panel.add(label3);
		panel.add(field3);
		panel.add(label4);
		panel.add(field4);
		panel.add(label5);
		panel.add(field5);
		panel.add(dpButton);
		panel.add(scroll);
		
		frame.add(panel);
		frame.setVisible(true);
		
		dpButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
	try {	String studNo = (field1.getText());
			int test1 = Integer.parseInt(field2.getText());
			int test2 = Integer.parseInt(field3.getText());
			int test3 = Integer.parseInt(field4.getText());
			int test4 = Integer.parseInt(field5.getText());
			int allMarks = test1+test2+test3+test4;
			int average = allMarks/4;
			String DP= list.getText() + "" + studNo + ", " + average + " %\n";		
			list.setText(DP);
		}
	catch (NumberFormatException ex){
		JOptionPane.showMessageDialog(null,"Enter valid details!!");
		}
			}
		});
	}
}