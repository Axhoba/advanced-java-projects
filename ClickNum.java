import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class ClickNum{
int count1, count2, num;
public ClickNum(){
JFrame frame = new JFrame();
frame.setTitle("Number of Clicks");
frame.setSize(300,250);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JPanel panel = new JPanel();
JLabel label = new JLabel("Total number of Clicks: ");
JLabel label1 = new JLabel();
JTextField field = new JTextField(15);
JButton butt = new JButton("CLICK ME PLEASE!!");

panel.add(label);
panel.add(label1);
panel.add(field);
panel.add(butt);

butt.addActionListener(new ActionListener(){
	public void actionPerformed(ActionEvent e){
		count1++;
		field.setText(Integer.toString(count1));
	}	
});

panel.addMouseListener(new MouseListener(){
	public void mouseClicked(MouseEvent e){
		count2++;
		num=count1+count2;
		label1.setText(Integer.toString(num));
	}
});

frame.add(panel);
frame.setVisible(true);
}
public static void main(String[] args){
	new ClickNum();
}
}