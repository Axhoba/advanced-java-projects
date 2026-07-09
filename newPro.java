import javax.swing.*;
import java.awt.*;

public class newPro {
public static void main(String[] args){
JPanel panel = new JPanel();
panel.setLayout(new FlowLayout(FlowLayout.RIGHT));

JLabel label = new JLabel("Enter a name: ");
JTextField txtfield = new JTextField (10);
JButton button1 = new JButton("Add");
JButton button2 = new JButton("count");
JButton button3 = new JButton("clear");
JTextArea area = new JTextArea(9,30);
panel.add(label);
panel.add(txtfield);
panel.add(button1);
panel.add(area);
panel.add(button2);
panel.add(button3);
JFrame frame = new JFrame ();
frame.setTitle("Hello Swing");
frame.setSize(350,250);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setResizable(false);
frame.add(panel);
frame.setVisible(true);


}
}