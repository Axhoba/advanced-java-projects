import java.awt.*;
import javax.swing.*;

class Testing {
public static void main(String[] args) {

/*JFrame frame = new JFrame();
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(new Dimension(320, 200));
frame.setTitle("Flow layout");
frame.setLayout(new FlowLayout());
frame.add(new JLabel("Type your ZIP Code: "));
frame.add(new JTextField(5));
frame.add(new JButton("Submit"));
frame.setVisible(true);*/

/*JFrame frame = new JFrame();
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(new Dimension(300, 200));
frame.setTitle("The grid");
// 2 rows, 3 columns
frame.setLayout(new GridLayout(2, 3));
for (int i = 1; i <= 6; i++) {
JButton button = new JButton();
button.setText("Button " + i);
frame.add(button);
}
frame.setVisible(true);*/

/*JFrame frame = new JFrame();
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(new Dimension(280, 240));
frame.setTitle("Run for the border");
frame.setLayout(new BorderLayout());
frame.add(new JButton("north"), BorderLayout.NORTH);
frame.add(new JButton("south"), BorderLayout.SOUTH);
frame.add(new JButton("west"), BorderLayout.WEST);
frame.add(new JButton("east"), BorderLayout.EAST);
frame.add(new JButton("center"), 
BorderLayout.CENTER);
frame.setVisible(true);*/

JFrame frame = new JFrame();
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(new Dimension(300, 250));
frame.setTitle("Soso's Calculator");
frame.setLayout(new BorderLayout());
JPanel centerPanel = new JPanel(new GridLayout(5, 3));

centerPanel.add(new JButton("Clear"));
centerPanel.add(new JButton("/"));
centerPanel.add(new JButton("x"));
centerPanel.add(new JButton("Del"));
centerPanel.add(new JButton("7"));
centerPanel.add(new JButton("8"));
centerPanel.add(new JButton("9"));
centerPanel.add(new JButton("-"));
centerPanel.add(new JButton("4"));
centerPanel.add(new JButton("5"));
centerPanel.add(new JButton("6"));
centerPanel.add(new JButton("+"));
centerPanel.add(new JButton("1"));
centerPanel.add(new JButton("2"));
centerPanel.add(new JButton("3"));
centerPanel.add(new JButton("="));
centerPanel.add(new JButton("%"));
centerPanel.add(new JButton("0"));
centerPanel.add(new JButton(","));


frame.add(centerPanel, BorderLayout.CENTER);
JPanel southPanel = new JPanel(new FlowLayout());
southPanel.add(new JLabel("Calculator: "));
southPanel.add(new JTextField(10));
frame.add(southPanel, BorderLayout.NORTH);
frame.setVisible(true);

}
}