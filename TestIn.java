import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class TestIn implements ActionListener{
public void actionPerformed(ActionEvent e){
		
                String[][] x = {{"khuli", "vee", "siphu"}, {"1234", "v2345", "342rf"}};
                int i=3, num=0,value=0;
		String puck =new String (pass.getPassword());
		while(num<i){
			if(x[0][num].equals(text.getText())){
		value=1;
				if(x[1][num].equals(puck)){
		value=2;
		}
		}
		num++;
		}

                 if(value==2){
			 JOptionPane.showMessageDialog(frame, "Successful Login");
		} 
                     else if (value==1) {
                            JOptionPane.showMessageDialog(frame, "Incorrect Username/Password");
                    }
			else {
			JOptionPane.showMessageDialog(frame, "Incorrect details!!");
		}
            }
        
	
}