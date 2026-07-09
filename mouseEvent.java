import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class mouseEvent{

public static void main(String[] args){
JFrame myframe = new JFrame();
myframe.setSize(300,300);
myframe.setLocation(50,50);
myframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JPanel mypanel = new JPanel();
JTextField txt = new JTextField(10);
mypanel.add(txt);
JLabel mylabel = new JLabel("LABALLLL");
mypanel.add(mylabel);
myframe.getContentPane().setBackground(Color.pink);

myframe.add(mypanel);
myframe.setVisible(true);


mypanel.addMouseListener(new MouseAdapter(){
int x, y, y2, count=0;
public void mouseClicked(MouseEvent e){
count++;
x= e.getX();
y= e.getY();
if(count==1){
mylabel.setText(x+", "+y);
} 

else if(y<y2){mylabel.setText("clicked above: "+x+", "+y);

}

else if(y>y2){mylabel.setText("clicked Below: "+x+", "+y);

}

else {mylabel.setText("clicked same y-axis position: "+x+", "+y);
}
y2= y;
txt.setText(""+count);


}
}); 
                                                                                                                     
}
}