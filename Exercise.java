import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class Exercise {
public static void main(String[] args) {

JFrame frame = new JFrame();
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(new Dimension(300, 200));
frame.setTitle("Sheyi's Holdings");
frame.setLayout(new FlowLayout());
JTextField text = new JTextField(10);
JLabel label = new JLabel("Enter username: ", text.RIGHT);
String a=text.getText();
JPasswordField pass = new JPasswordField(10);
JLabel labelPass = new JLabel("Enter password: ", pass.RIGHT);
char [] b = pass.getPassword();
JButton button = new JButton("Submit");
button.addActionListener(new ActionListener(){
@Override
public void actionPerformed(ActionEvent b){
String n="",m="";
String [] x ={"khuli", "vee", "siphu"};
String [] y = {"1234", "v2345", "342rf"};
for (int i=0;i<3;i++){
	if (n==x[i])
	  if (m==y[i])
		JOptionPane.showMessageDialog(frame, "Successful 		Login");
		else
		JOptionPane.showMessageDialog(frame,"Incorrect 		Username/Password");
};
}
});

frame.add(label);
frame.add(text);
frame.add(labelPass);
frame.add(pass);
frame.add(button);
frame.setVisible(true);

}
}
