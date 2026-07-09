import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Test1 {

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(new Dimension(300, 200));
        frame.setTitle("Sheyi's Holdings");
        frame.setLayout(new FlowLayout());
        JTextField text = new JTextField(10);
        JLabel label = new JLabel("Enter username: ", text.RIGHT);
        JPasswordField pass = new JPasswordField(10);
        JLabel labelPass = new JLabel("Enter password: ", pass.RIGHT);
        JButton button = new JButton("Submit");
		JButton button1 = new JButton("Sign up?");
		frame.setVisible(true);
		
		frame.add(label);
        frame.add(text);
        frame.add(labelPass);
        frame.add(pass);
        frame.add(button);
		frame.add(button1);
		
        ActionListener buttonListener = new ActionListener(){
		//button.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Object but = e.getSource();
				if (but==button){
						String[][] x = {{"khuli", "vee", "siphu"}, {"1234", "v2345", "342rf"}};
                int i=3,value=0;
		String puck =new String (pass.getPassword());
		for (int num=0;num<i;num++){
			if(x[0][num].equals(text.getText())){
		value=1;
				if(x[1][num].equals(puck)){
		value=2;
		}
		}
	
		}
				
                 if(text.getText().equals("")){
					 JOptionPane.showMessageDialog(frame, "No details entered, please fill in.");
			 
		} 
					else if (value==2){
						JOptionPane.showMessageDialog(frame, "Successful Login");
					}
						else {
                            JOptionPane.showMessageDialog(frame, "Incorrect Username/Password");
                    }
			/*else {
			JOptionPane.showMessageDialog(frame, "Incorrect details!!");
		}*/
				}
				
			if (but==button1){
				frame.setVisible(false);
		JFrame frame1 = new JFrame();
		frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setSize(new Dimension(300, 200));
        frame1.setTitle("Sheyi's Holdings");
        frame1.setLayout(new FlowLayout());
        JTextField text11 = new JTextField(10);
        JLabel label11 = new JLabel("Enter username: ", text.RIGHT);
        JPasswordField pass11 = new JPasswordField(10);
        JLabel labelPass11 = new JLabel("Enter password: ", pass.RIGHT);
		JPasswordField pass1 = new JPasswordField(10);
        JLabel labelPass1 = new JLabel("Retype password: ", pass1.RIGHT);
		JButton button2 = new JButton("Sign up");
				//JOptionPane.showMessageDialog(frame,"Use this for Sign up?");
				
				frame1.add(label11);
        frame1.add(text11);
        frame1.add(labelPass11);
        frame1.add(pass11);
		frame1.add(labelPass1);
        frame1.add(pass1);
        frame1.add(button2);
		
		frame1.setVisible(true);
				
			}
			}
            };

        
		
		
		
		button.addActionListener(buttonListener);
		button1.addActionListener(buttonListener);
        

    }
}
