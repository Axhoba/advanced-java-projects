import java.awt.*;
import javax.swing.*;

public class Components{
public static void main(String[] args){

JFrame frame = new JFrame();
frame.setSize(550,450);
frame.setTitle("Scheduling of session!");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JPanel panel = new JPanel();
panel.setLayout(null);

/*JLabel label1 = new JLabel("Enter your name: ");
label1.setBounds(10,10,200,20);
JTextField field = new JTextField();
field.setBounds(120,10,100,20);
JLabel label2 = new JLabel("Enter your password: ");
label2.setBounds(230,10,200,20);
JPasswordField pass = new JPasswordField();
pass.setBounds(380,10,100,20);

JLabel label3 = new JLabel("Choose in the list below:  ");
label3.setBounds(10,40,400,20);
String[] nums = new String[]{"Zero","One","Two","Three","Four","Five"};
JList list = new JList(nums);
//JTextArea area = new JTextArea();
JScrollPane scroll = new JScrollPane(list);
scroll.setBounds(10,60,220,95);
JLabel label4 = new JLabel("Choose language: ");
label4.setBounds(240,60,150,20);
String[] choices = new String[]{"C","C++","Java","JavaScript"};
JComboBox combo = new JComboBox(choices);
combo.setEditable(true);
combo.setBounds(350,60,100,20);

JLabel label5 = new JLabel("Pick a Tutor: ");
label5.setBounds(10,170,100,20);
JCheckBox check1 = new JCheckBox("Axhoba");
check1.setBounds(10,200,100,20);
JCheckBox check2 = new JCheckBox("Khulile");
check2.setBounds(10,230,100,20);
JCheckBox check3 = new JCheckBox("Luthando");
check3.setBounds(10,260,100,20);
JCheckBox check4 = new JCheckBox("Sheyi");
check4.setBounds(10,290,100,20);

JLabel label6 = new JLabel("Duration of the session ");
label6.setBounds(120,170,150,20);
ButtonGroup group = new ButtonGroup();
JRadioButton time1 = new JRadioButton("30 minutes");
time1.setBounds(120,200,100,20);
JRadioButton time2 = new JRadioButton("<1 hour");
time2.setBounds(120,230,100,20);
JRadioButton time3 = new JRadioButton(">2 hours");
time3.setBounds(120,260,100,20);
JRadioButton time4 = new JRadioButton("<3 hours");
time4.setBounds(120,290,100,20);
//ImageIcon img = new ImageIcon("home.png");
//JLabel label7 = new JLabel(img);
//label7.setBounds(120,320,300,300);

JMenuBar bar = new JMenuBar();
//bar.setBounds(120,320,100,20);
JMenu file = new JMenu("File");
JMenu options = new JMenu("Options");
JMenu help = new JMenu("Help");
JMenu suboptions = new JMenu("SubOptions");

JMenuItem alpha = new JMenu("Alpha");
JMenuItem gamma = new JMenu("Gamma");
JMenuItem delta = new JMenu("Delta");

suboptions.add(alpha);
suboptions.add(gamma);
suboptions.add(delta);

options.add(suboptions);

bar.add(file);
bar.add(options);
bar.add(help);

frame.setJMenuBar(bar);
bar.add(options);
bar.add(help);

group.add(time1);
group.add(time2);
group.add(time3);
group.add(time4);

panel.add(label1);
panel.add(field);
panel.add(label2);
panel.add(pass);
panel.add(label3);
panel.add(scroll);
panel.add(label4);
panel.add(combo);
panel.add(label5);
panel.add(check1);
panel.add(check2);
panel.add(check3);
panel.add(check4);
panel.add(label6);
panel.add(time1);
panel.add(time2);
panel.add(time3);
panel.add(time4);
//panel.add(label7);*/
JMenuBar menu;
JMenu file, options,submenu;
JMenuItem menuItem;
JRadioButtonMenuItem rbMenuItem;
JCheckBoxMenuItem cbMenuItem;

menuBar = new JMenuBar();

file=new JMen("File");
file.setMnemonic(KeyEvent.VK_F);
menuBar.add(file);
submenu = new JMenu("New");
	menuItem = new JMenuItem("Text");
	submenu.add(menuItem);
	menuItem = new JMenuItem("Picture",new ImageIcon("iconsmile.jpeg"));
	submenu.add(menuItem);
	menuItem = new JMenuItem("Audio");
	submenu.add(menuItem);
file.add(submenu);
menuItem = new JMenuItem("Close", new ImageIcon("iconnose.jpeg"));
menuItem.setMnemonic(KeyEvent.VK_C);
file.add(menuItem);
file.addSeparator();

menuItem = new JMenuItem("Print");
menu.setMnemonic(KeyEvent.VK_P);
file.add(menuItem);
menuItem = new JMenuItem("Exit");
menuItem.setMnemonic(KeyEvent.VK_E);
file.add(menuItem);
options = new JMenu("Options");
ButtonGroup typegroup = new ButtonGroup();
rbMenuItem=newJRadioButtonMenuItem("PNG");
typegroup.add(rbMenuItem);
options.add(rbMenuItem);
rbMenuItem=JRadioButtonMenuItem("JPG");
typegroup.add(rbMenuItem);
options.add(rbMenuItem);
rbMenuItem=newJRadioButtonMenuItem("BMP");
typegroup.add(rbMenuItem);
typegroup.add(rbMenuItem);
options.add(rbMenuItem);
options.addSeparator();
menuBar.add(options);
cbMenuItem = new JCheckBoxMenuItem("Description");
options.add(cbMenuItem);
cbMenuItem = new JCheckBoxMenuItem("Thumbnail");
options.add(cbMenuItem);
cbMenuItem = new JCheckBoxMenuItem("Information");
options.add(cbMenuItem);
mainFrame.setJMenuBar(menuBar);

frame.add(panel);
frame.setVisible(true);
}
}