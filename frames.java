import java.awt.*;
import javax.swing.*;

class frames {

    public static void main(String[] args) {
	JFrame frame = new JFrame();
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(new Dimension(300, 100));
frame.setTitle("Siphumelele's frame!");
String name = JOptionPane.showInputDialog(null,
"What is your nickname, fool?");
JOptionPane.showMessageDialog(null, "The nickname is " + name + ", fool!!");


}
}