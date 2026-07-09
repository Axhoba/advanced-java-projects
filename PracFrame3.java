import java.awt.*;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.event.*;
import javax.swing.*;
import javax.swing.BorderFactory;

class PracFrame3{
	String item;
	int r=0,g=0,b=0,r1=255,g1=255,b1=255;
	public PracFrame3(){
		
JFrame frame = new JFrame();
frame.setTitle("Sign");
frame.setSize(750,600);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JPanel panel= new JPanel();
panel.setLayout(null);
JLabel font = new JLabel("Font");
font.setBounds(10,20,115,24);
String[] fontStyle = {"Dialog","Serif","SansSerif","Monospaced","Dialog","DialogInput"};
JComboBox fonts = new JComboBox(fontStyle);
fonts.setBounds(50,20,100,30);
JLabel fontSize = new JLabel("Size");
fontSize.setBounds(170,20,115,24);
JTextField number = new JTextField("12");
number.setBounds(210,20,50,20);
JCheckBox bold = new JCheckBox("Bold");
bold.setBounds(270,20,60,20);
JCheckBox italic = new JCheckBox("Italic");
italic.setBounds(330,20,60,20);

JLabel alignment = new JLabel("| Alignment");
alignment.setBounds(410,20,70,20);
ButtonGroup radioGroup = new ButtonGroup();
JRadioButton leftRadio = new JRadioButton("Left");
leftRadio.setBounds(490,20,60,20);
JRadioButton centerRadio = new JRadioButton("Center");
centerRadio.setBounds(550,20,70,20);
JRadioButton rightRadio = new JRadioButton("Right");
rightRadio.setBounds(620,20,60,20);

radioGroup.add(leftRadio);
radioGroup.add(centerRadio);
radioGroup.add(rightRadio);

panel.add(font);
panel.add(fonts);
panel.add(fontSize);
panel.add(number);
panel.add(bold);
panel.add(italic);
panel.add(alignment);
panel.add(leftRadio);
panel.add(centerRadio);
panel.add(rightRadio);


JLabel textColor = new JLabel("Text color");
textColor.setBounds(10,80,60,20);

JLabel red1 = new JLabel("Red");
red1.setBounds(120,80,60,20);
JSlider sliderRed = new JSlider(JSlider.HORIZONTAL,0,255,0);
sliderRed.setMajorTickSpacing(50);
sliderRed.setMinorTickSpacing(10);
sliderRed.setPaintTicks(true);
sliderRed.setBounds(150,70,150,30);

JLabel green1 = new JLabel("Green");
green1.setBounds(310,80,60,20);
JSlider sliderGreen = new JSlider(JSlider.HORIZONTAL,0,255,0);
sliderGreen.setMajorTickSpacing(50);
sliderGreen.setMinorTickSpacing(10);
sliderGreen.setPaintTicks(true);
sliderGreen.setBounds(360,70,150,30);

JLabel blue1 = new JLabel("Blue");
blue1.setBounds(520,80,60,20);
JSlider sliderBlue = new JSlider(JSlider.HORIZONTAL,0,255,0);
sliderBlue.setMajorTickSpacing(50);
sliderBlue.setMinorTickSpacing(10);
sliderBlue.setPaintTicks(true);
sliderBlue.setBounds(550,70,150,30);

JLabel background = new JLabel("Background");
background.setBounds(10,140,100,20);

JLabel red2 = new JLabel("Red");
red2.setBounds(120,140,60,20);
JSlider sliderRed1 = new JSlider(JSlider.HORIZONTAL,0,255,255);
sliderRed1.setMajorTickSpacing(50);
sliderRed1.setMinorTickSpacing(10);
sliderRed1.setPaintTicks(true);
sliderRed1.setBounds(150,140,150,30);

JLabel green2 = new JLabel("Green");
green2.setBounds(310,140,60,20);
JSlider sliderGreen1 = new JSlider(JSlider.HORIZONTAL,0,255,255);
sliderGreen1.setMajorTickSpacing(50);
sliderGreen1.setMinorTickSpacing(10);
sliderGreen1.setPaintTicks(true);
sliderGreen1.setBounds(360,140,150,30);

JLabel blue2 = new JLabel("Blue");
blue2.setBounds(520,140,60,20);
JSlider sliderBlue1 = new JSlider(JSlider.HORIZONTAL,0,255,255);
sliderBlue1.setMajorTickSpacing(50);
sliderBlue1.setMinorTickSpacing(10);
sliderBlue1.setPaintTicks(true);
sliderBlue1.setBounds(550,140,150,30);


panel.add(textColor);
panel.add(red1);
panel.add(sliderRed);
panel.add(green1);
panel.add(sliderGreen);
panel.add(blue1);
panel.add(sliderBlue);
panel.add(background);
panel.add(red2);
panel.add(sliderRed1);
panel.add(green2);
panel.add(sliderGreen1);
panel.add(blue2);
panel.add(sliderBlue1);


JLabel text = new JLabel("Text");
text.setBounds(10,200,115,30);
JTextField textfld = new JTextField();
textfld.setBounds(45,200,670,30);
JLabel border = new JLabel("Border: ");
border.setBounds(15,260,115,20);
JLabel color = new JLabel("Color ");
color.setBounds(70,260,115,20);
String[] colors ={"White","Black","Blue","Yellow","Green"};
JComboBox colorArr = new JComboBox(colors);
colorArr.setBounds(110,260,115,20);
JLabel width = new JLabel("Width");
width.setBounds(230,260,115,20);
String[] widths = {"5","6","7","8","9","10"};
JComboBox widthArr = new JComboBox(widths);
widthArr.setBounds(280,260,50,20);
JCheckBox check = new JCheckBox("Transparent background");
check.setBounds(370,260,190,15);
JButton butt1 = new JButton("Reset to default");
butt1.setBounds(565,250,150,30);
JTextArea area = new JTextArea();
area.setBorder(BorderFactory.createLineBorder(Color.black));
area.setBounds(10,320,710,200);


panel.add(text);
panel.add(textfld);
panel.add(border);
panel.add(color);
panel.add(colorArr);
panel.add(width);
panel.add(widthArr);
panel.add(check);
panel.add(butt1);
panel.add(area);

frame.add(panel);
frame.setVisible(true);

sliderRed.addChangeListener(new ChangeListener() {
		@Override
        public void stateChanged(ChangeEvent e) {

          JSlider sliderRed = (JSlider) e.getSource();
            r = sliderRed.getValue();
			area.setForeground(new Color(r, g, b));
        }
    });
	
	sliderGreen.addChangeListener(new ChangeListener() {
		@Override
        public void stateChanged(ChangeEvent e) {

          JSlider sliderGreen = (JSlider) e.getSource();
            g = sliderGreen.getValue();
			area.setForeground(new Color(r, g, b));
        }
    });
	
	sliderBlue.addChangeListener(new ChangeListener() {
		@Override
        public void stateChanged(ChangeEvent e) {

          JSlider sliderBlue = (JSlider) e.getSource();
            b = sliderBlue.getValue();
			area.setForeground(new Color(r, g, b));
        }
    });

sliderRed1.addChangeListener(new ChangeListener() {
		@Override
        public void stateChanged(ChangeEvent e) {

          JSlider sliderRed1 = (JSlider) e.getSource();
            r1 = sliderRed1.getValue();
			area.setBackground(new Color(r1, g1, b1));
        }
    });
	
	sliderGreen1.addChangeListener(new ChangeListener() {
		@Override
        public void stateChanged(ChangeEvent e) {

          JSlider sliderGreen1 = (JSlider) e.getSource();
            g1 = sliderGreen1.getValue();
			area.setBackground(new Color(r1, g1, b1));
        }
    });
	
	sliderBlue1.addChangeListener(new ChangeListener() {
		@Override
        public void stateChanged(ChangeEvent e) {

          JSlider sliderBlue1 = (JSlider) e.getSource();
            b1 = sliderBlue1.getValue();
			area.setBackground(new Color(r1, g1, b1));
        }
    });
	
	fonts.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			
			JComboBox source = (JComboBox) e.getSource();
			item =(String) source.getSelectedItem();
			area.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));
		}
		
	});
	
	textfld.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			area.setText(area.getText() +"\n"+ textfld.getText());
			textfld.setText(null);
	}
	});
	
		number.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			if(italic.isSelected() && bold.isSelected()){
			area.setFont(new Font(item, Font.ITALIC|Font.BOLD, Integer.valueOf(number.getText())));
			}else if(italic.isSelected() && !bold.isSelected()){
				area.setFont(new Font(item, Font.ITALIC|Font.PLAIN, Integer.valueOf(number.getText())));
			}else if(!italic.isSelected() && bold.isSelected()){
			area.setFont(new Font(item,Font.BOLD, Integer.valueOf(number.getText())));
			}else{
			area.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));	
			}
	}
	});
	
			bold.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			if(italic.isSelected() && bold.isSelected()){
			area.setFont(new Font(item, Font.ITALIC|Font.BOLD, Integer.valueOf(number.getText())));
			}else if(italic.isSelected() && !bold.isSelected()){
				area.setFont(new Font(item, Font.ITALIC|Font.PLAIN, Integer.valueOf(number.getText())));
			}else if(!italic.isSelected() && bold.isSelected()){
			area.setFont(new Font(item,Font.BOLD, Integer.valueOf(number.getText())));
			}else{
			area.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));	
			}
	}
	});
	
				italic.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			if(italic.isSelected() && bold.isSelected()){
			area.setFont(new Font(item, Font.ITALIC|Font.BOLD, Integer.valueOf(number.getText())));
			}else if(italic.isSelected() && !bold.isSelected()){
				area.setFont(new Font(item, Font.ITALIC|Font.PLAIN, Integer.valueOf(number.getText())));
			}else if(!italic.isSelected() && bold.isSelected()){
			area.setFont(new Font(item,Font.BOLD, Integer.valueOf(number.getText())));
			}else{
			area.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));	
			}
	}
	});
	
			/*		leftRadio.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			area.setAlignment(LEFT);
	}
	});
	
						rightRadio.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			area.getStyle().setAlignment(RIGHT);
	}
	});
	
						centerRadio.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			area.getStyle().setAlignment(CENTER);
	}
	});*/
	
	}

public static void main(String[] args) {
new PracFrame3();

}
}