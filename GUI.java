import java.awt.*;
import javax.swing.*;
import javax.swing.JPanel;
import java.awt.event.*;

public class GUI implements ActionListener{
	JTextField textF= new JTextField();
	JButton add,clear,count;
	DefaultListModel name;
	JList names;
	
public GUI(){
	JFrame frame= new JFrame("Hello Swing");
		frame.setSize(new Dimension(500,500));
		frame.setLocation(new Point( 50,10));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		


		JPanel panel= new JPanel();
		frame.add(panel);
		panel.setLayout(null);

		JLabel label= new JLabel("Enter a name");
		label.setBounds(10,20,80,25);
		panel.add(label);
		

		textF.setBounds(100,20,165,25);
		panel.add(textF);
		
		
		add= new JButton("Add");
		add.setBounds(280,20,80,25);
		panel.add(add);
		add.addActionListener(this);
		
		clear= new JButton("Clear");
		clear.setBounds(280,280,80,25);
		panel.add(clear);
		clear.addActionListener(this);
		
		count=new JButton("Count");
		count.setBounds( 190,280,80,25);
		panel.add(count);
		count.addActionListener(this);
		
		name= new DefaultListModel();
		names= new JList(name);
		names.setBounds(10,60,350,200);
		panel.add(names);
		
		frame.setResizable(false);
		frame.setVisible(true);
}
public void actionPerformed(ActionEvent e){
	Object button= e.getSource();
	if(button==add){

		name.addElement(textF.getText()+("\n"));
		textF.setText("");
	}
	
	if(button==count){
		int counter=names.getModel().getSize();
		JOptionPane.showMessageDialog(null,"Number of names entered: "+ counter);
	}
	
	if(button==clear){
		int choose= JOptionPane.showConfirmDialog(null,"Are you sure you want to clear aleady entered names?");
		if(choose==JOptionPane.YES_OPTION) {
    		JOptionPane.showMessageDialog(null,"Clearing...");
			name.clear();
    	}
    	else{JOptionPane.showMessageDialog(null,"Cancelled ");
    	}

	}
}

public static void main(String[]args){
	new GUI();
	
	}

}