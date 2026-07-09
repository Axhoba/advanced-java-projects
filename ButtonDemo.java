import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ButtonDemo extends JFrame {
   private JTextField textField;
   private JButton factorialButton, doubleButton, timeButton;
   
   public ButtonDemo() {
      super("Button Demo");
      
      // Create the text field and buttons
      textField = new JTextField(10);
      factorialButton = new JButton("Factorial");
      doubleButton = new JButton("Double");
      timeButton = new JButton("Time");
      
      // Add the components to the frame
      Container c = getContentPane();
      c.setLayout(new FlowLayout());
      c.add(textField);
      c.add(factorialButton);
      c.add(doubleButton);
      c.add(timeButton);
      
      // Create the action listeners and attach them to the buttons
      factorialButton.addActionListener(new FactorialListener());
      doubleButton.addActionListener(new DoubleListener());
      timeButton.addActionListener(new TimeListener());
      
      // Set the frame properties
      setSize(300, 200);
      setVisible(true);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   }
   
   // Listener for the factorial button
   private class FactorialListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         int num = Integer.parseInt(textField.getText());
         int factorial = 1;
         
         for (int i = 1; i <= num; i++) {
            factorial *= i;
         }
         
         JOptionPane.showMessageDialog(null, num + "! = " + factorial);
      }
   }
   
   // Listener for the double button
   private class DoubleListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         int num = Integer.parseInt(textField.getText());
         int doubled = num * 2;
         
         JOptionPane.showMessageDialog(null, num + " doubled = " + doubled);
      }
   }
   
   // Listener for the time button
   private class TimeListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         int num = Integer.parseInt(textField.getText());
         int hours = num / 3600;
         int minutes = (num % 3600) / 60;
         int seconds = num % 60;
         
         JOptionPane.showMessageDialog(null, num + " seconds = " + hours + " hours, " + minutes + " minutes, " + seconds + " seconds");
      }
   }
   
   public static void main(String[] args) {
      new ButtonDemo();
   }
}
