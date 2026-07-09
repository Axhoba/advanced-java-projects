import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.event.*;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.awt.ComponentOrientation;


public class GUI3{
 static int red = 0, green=0, blue=0,red1 = 255, green1=255, blue1=255;
    public static void main(String[] args){

     JFrame frame = new JFrame();
     frame.setSize(620,470);
     frame.setLocation(new Point(350,200));
     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
     JLabel label = new JLabel("                                                    X");
     JLabel label1 = new JLabel("Sign                                        ");
     Border grayline = BorderFactory.createLineBorder(Color.gray);
     panel.setBorder(grayline);
     panel.add(label1);
     panel.add(label);
     JPanel panel9 = new JPanel(new FlowLayout());
     Border grayline2 = BorderFactory.createLineBorder(Color.gray);
     panel9.setBorder(grayline2);
    
   
     JLabel label2 = new JLabel("Font");
     JLabel label3 = new JLabel("  Size  ");
     JLabel label4 = new JLabel("| Alignment");
     JTextField txt = new JTextField(3);
     JCheckBox cbox = new JCheckBox("Bold", true);
     JCheckBox cbox1 = new JCheckBox("Italic", true);
     String[] Dialog = new String[]{"Dialog"};
     JComboBox combo = new JComboBox(Dialog);
     combo.setPreferredSize(new Dimension(90,28));
     ButtonGroup buttonG = new ButtonGroup();
     JRadioButton rbutton = new JRadioButton("Left");
     JRadioButton rbutton1 = new JRadioButton("Center");
     JRadioButton rbutton2 = new JRadioButton("Right");
     buttonG.add(rbutton);
     buttonG.add(rbutton1);
     buttonG.add(rbutton2);
     
     JPanel panel1 = new JPanel(new FlowLayout());
     panel1.add(label2);
     panel1.add(combo);
     panel1.add(label3);
     panel1.add(txt);
     panel1.add(cbox);
     panel1.add(cbox1);
     panel1.add(label4);
     panel1.add(rbutton);
     panel1.add(rbutton1);
     panel1.add(rbutton2);
     
     JPanel panel2 = new JPanel();
     panel2.setLayout(new GridLayout(2,7));
     panel2.setPreferredSize(new Dimension(600,40));
     JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 255, 0);
     slider.setPreferredSize(new Dimension(200,50));

     JSlider slider1 = new JSlider(JSlider.HORIZONTAL, 0, 255, 0);
     slider1.setPreferredSize(new Dimension(200,20));
     JSlider slider2 = new JSlider(JSlider.HORIZONTAL, 0, 255, 0);
     slider2.setPreferredSize(new Dimension(200,20));
     JSlider slider3 = new JSlider(JSlider.HORIZONTAL, 0, 255, 255);
     slider3.setPreferredSize(new Dimension(200,20));
     JSlider slider4 = new JSlider(JSlider.HORIZONTAL, 0, 255, 255);
     slider4.setPreferredSize(new Dimension(200,20));
     JSlider slider5 = new JSlider(JSlider.HORIZONTAL, 0, 255, 255);
     slider5.setPreferredSize(new Dimension(200,20));
     JLabel label5 = new JLabel("Text color");
     JLabel label6 = new JLabel("                 Red");
     JLabel label7 = new JLabel("               Green");
     JLabel label8 = new JLabel("                Blue");
     JLabel label9 = new JLabel("Background");
     JLabel label10 = new JLabel("                 Red");
     JLabel label11 = new JLabel("               Green");
     JLabel label12 = new JLabel("                Blue");

     panel2.add(label5);
     panel2.add(label6);
     panel2.add(slider);
     panel2.add(label7);
     panel2.add(slider1);
     panel2.add(label8);
     panel2.add(slider2);
     panel2.add(label9);
     panel2.add(label10);
     panel2.add(slider3);
     panel2.add(label11);
     panel2.add(slider4);
     panel2.add(label12);
     panel2.add(slider5);
    
     JPanel panel4 = new JPanel(new FlowLayout());
     JLabel label13 = new JLabel("Text     ");
     JTextField txt10 = new JTextField(49); 

     panel4.add(label13);
     panel4.add(txt10);

     JPanel panel5 = new JPanel(new FlowLayout());
     JLabel label14 = new JLabel("         Border:   ");
     JLabel label15 = new JLabel("Color");
     JLabel label16 = new JLabel("   Width");
     String[] txt4 = new String[]{"Blue", "Red", "Yellow", "Green", "White"};
     
     JComboBox combo2 = new JComboBox(txt4);
     String[] txt5 = new String[]{"1", "2", "3", "4", "5"};
     JComboBox combo3 = new JComboBox(txt5);
     JLabel label17 = new JLabel("    ");
     JCheckBox checkye = new JCheckBox("Transparent background", false);
     JButton butt = new JButton("Reset to default");
     JTextArea txtA = new JTextArea();
     txtA.setPreferredSize(new Dimension(590,200));
     Border txtb = BorderFactory.createLineBorder(Color.black);
     txtA.setBorder(txtb);


     slider.addChangeListener(new ChangeListener(){
     @Override
     public void stateChanged(ChangeEvent e){
     JSlider slider = (JSlider) e.getSource();
     red = slider.getValue();
     txtA.setForeground(new Color(red,green,blue));
     
     }
     });
     
     slider1.addChangeListener(new ChangeListener(){
     @Override
     public void stateChanged(ChangeEvent e){
     JSlider slider1= (JSlider) e.getSource();
     green = slider1.getValue();
     txtA.setForeground(new Color(red,green,blue));
     
     }
     });

     slider2.addChangeListener(new ChangeListener(){
     @Override
     public void stateChanged(ChangeEvent e){
     JSlider slider2 = (JSlider) e.getSource();
     blue = slider2.getValue();
     txtA.setForeground(new Color(red,green,blue));
     
     }
     });
     
     slider3.addChangeListener(new ChangeListener(){
     @Override
     public void stateChanged(ChangeEvent e){
     JSlider slider3 = (JSlider) e.getSource();
     red1 = slider3.getValue();
     txtA.setBackground(new Color(red1,green1,blue1));
     
     }
     });
    
     slider4.addChangeListener(new ChangeListener(){
     @Override
     public void stateChanged(ChangeEvent e){
     JSlider slider4 = (JSlider) e.getSource();
     green1 = slider4.getValue();
     txtA.setBackground(new Color(red1,green1,blue1));
     
     }
     });
     slider5.addChangeListener(new ChangeListener(){
     @Override
     public void stateChanged(ChangeEvent e){
     JSlider slider5 = (JSlider) e.getSource();
     blue1 = slider5.getValue();
     txtA.setBackground(new Color(red1,green1,blue1));
     
     }
     });
     
	 //Setting to defaults!!
	 
     butt.addActionListener(new ActionListener(){
     public void actionPerformed(ActionEvent e){

     txtA.setFont( new Font("sherif",Font.PLAIN,12));
     txtA.setForeground(Color.black);
    
     txtA.ComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

     txtA.setBackground(Color.white);
   // txtb.setBorder(new LineBorder(Color.BLACK, 5, true));
     }
     });
	 
	 //Transparency
	 
    checkye.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent e){
    if(checkye.isSelected()){
        txtA.setOpaque(false);
        txtA.setBackground(new Color(0, 0, 0, 0));
     }else{
        txtA.setOpaque(true);
        txtA.setBackground(new Color(red1, green1, blue1));
    }
}});
     


     panel5.add(label14);
     panel5.add(label15);
     panel5.add(combo2);
     panel5.add(label16);
     panel5.add(combo3);
     panel5.add(label17);
     panel5.add(checkye);
     panel5.add(butt);
     


panel9.add(panel1);
panel9.add(panel2);
panel9.add(panel4);
panel9.add(panel5);
panel9.add(txtA);
frame.add(panel9);
frame.add(panel, BorderLayout.NORTH);
frame.setResizable(false);
frame.setVisible(true);

}
}