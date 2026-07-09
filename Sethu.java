import java.awt.*;
import javax.swing.*;

public class Sethu{
public static void main(String[] args){
JFrame frame = new JFrame();
frame.setTitle("Sethu and Sheyi's friendship");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(550,220);

JPanel panel = new JPanel();
panel.setLayout(null);
JLabel label1 = new JLabel("This is a proposal, a treaty that is serious! LIFE or DEATH!");
label1.setBounds(10,10,600,20);
JLabel label2 = new JLabel("Do you solemnly swear to be a best friend, a sworn friend to Siphumelele Sheyi forever?");
label2.setBounds(10,40,600,20);
JLabel label3 = new JLabel("Here are choices: ");
label3.setBounds(10,80,150,20);
JCheckBox check1 = new JCheckBox("Yes");
check1.setBounds(130,80,70,20);
JCheckBox check2 = new JCheckBox("No");
check2.setBounds(130,110,70,20);
JCheckBox check3 = new JCheckBox("Maybe");
check3.setBounds(130,140,70,20);

panel.add(label1);
panel.add(label2);
panel.add(label3);
panel.add(check1);
panel.add(check2);
panel.add(check3);


frame.add(panel);
frame.setVisible(true);

}}