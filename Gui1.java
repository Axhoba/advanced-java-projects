import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
//Adds a name to a listbox, had an add, clear and count button. Can clear the whole list and count how many names are inserted in the listbox.

class Gui1 {

public static void main(String[] args) {

JPanel panel= new JPanel();
panel.setLayout(null);

JLabel label = new JLabel("Enter a name: ");
label.setBounds(10,20,100,30);
JTextField text = new JTextField();
text.setBounds(110,20,165,25);
JButton butt1 = new JButton("Add");
butt1.setBounds(290,20,80,25);
JButton butt2 = new JButton("Count");
butt2.setBounds(290,280,80,25);
JButton butt3 = new JButton("Clear");
butt3.setBounds( 200,280,80,25);

DefaultListModel model = new DefaultListModel();
JList list = new JList(model);
list.setBounds(10,60,350,200);
//JScrollPane scrollPane = new JScrollPane(list);
//scrollPane.setPreferredSize(new Dimension(300,150));
//JTextArea area = new JTextArea(9,30);
panel.add(label);
panel.add(text);
panel.add(butt1);
panel.add(list);
//panel.add(scrollPane);
panel.add(butt2);
panel.add(butt3);

ActionListener buttonListener = new ActionListener(){
		       public void actionPerformed(ActionEvent e){
                Object but = e.getSource();
				if (but==butt1){
					if (text.getText().equals("")){
						JOptionPane.showMessageDialog(null,"Enter a valid text!");
					}	
					else {
						model.addElement(text.getText()+("\n")); 
						 }
					text.setText("");
				}
				if (but==butt2){
				int count = list.getModel().getSize();
				JOptionPane.showMessageDialog(null,"The number of names entered are: " + count);
				}
				
				if (but==butt3){
				int choice = JOptionPane.showConfirmDialog(null,"Do you want to clear the entered names?");
				if (choice==JOptionPane.YES_OPTION){
					model.clear();
				}
				else {
					JOptionPane.showMessageDialog(null,"Cancelled");
				}
				}
			}
            };				

JFrame frame = new JFrame();
frame.setTitle("Hello Swing");
frame.setSize(500,400);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setResizable(false);
frame.add(panel);
frame.setVisible(true);

butt1.addActionListener(buttonListener);
butt2.addActionListener(buttonListener);
butt3.addActionListener(buttonListener);
}
}
