import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class MouseEventMe {
public static void main(String[] args){

JFrame frame = new JFrame();
frame.setTitle("Hey Mouse!");
frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
frame.setSize(550,300);
frame.setLayout(null);
frame.setBackground(Color.pink);

JLabel label = new JLabel("Label for the count: ");
label.setBounds(10,10,150,20);
JLabel label1 = new JLabel("Value ");
label1.setBounds(270,10,250,20);
JTextField field = new JTextField();
field.setBounds(150,10,100,20);

frame.add(label);
frame.add(label1);
frame.add(field);
frame.setVisible(true);

frame.addMouseListener(new MouseAdapter(){
int xValue, yValue, yCarrier, counter=0;
public void mouseClicked(MouseEvent e){
counter++;
xValue=e.getX();
yValue=e.getY();
if(counter==1){
label1.setText(xValue+", "+yValue);
}

else if (yValue<yCarrier)
{
label1.setText("Clicked above previous y-values: " +xValue+", "+yValue);
}

else if (yValue>yCarrier)
{
label1.setText("Clicked below previous y-values: "  +xValue+", "+yValue);
}

else {label1.setText("Clicked the same y-axis position: "  +xValue+", "+yValue);
}
yCarrier=yValue;
field.setText("The count is: " + counter);


}
});


}
}