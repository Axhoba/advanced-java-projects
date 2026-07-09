import java.awt.*;
import javax.swing.*;
import javax.swing.BorderFactory;
import java.awt.event.*;
import javax.swing.event.*;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;
import java.awt.ComponentOrientation;

//Allows you to insert a text, change it's font, font color, width, size, style and so on. It also allows you to reset to default, 
//make the background transparent, change the background color, align left or right and so on.
class Gui3 {

public static void main(String[] args) {
JFrame frame = new JFrame();
frame.setTitle("Sign");
frame.setSize(750,700);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JPanel panel= new JPanel();
panel.setLayout(null);
JLabel font = new JLabel("Font");
font.setBounds(10,20,115,24);
String[] fontStyle = {"Dialog","Arial","Times New Roman","Oswald","Serif","Monospaced"};
JComboBox fonts = new JComboBox(fontStyle);
fonts.setBounds(50,20,100,30);
JLabel fontSize = new JLabel("Size");
fontSize.setBounds(170,20,115,24);
JTextField number = new JTextField("12");
number.setBounds(210,20,50,20);
JCheckBox bold = new JCheckBox("Bold");
bold.setSelected(true);
bold.setBounds(270,20,60,20);
JCheckBox italic = new JCheckBox("Italic");
italic.setBounds(330,20,60,20);

JLabel alignment = new JLabel("| Alignment");
alignment.setBounds(410,20,70,20);
ButtonGroup radioGroup = new ButtonGroup();
JRadioButton leftRadio = new JRadioButton("Left");
leftRadio.setSelected(true);
leftRadio.setBounds(490,20,60,20);
JRadioButton centerRadio = new JRadioButton("Center");
centerRadio.setBounds(550,20,70,20);
JRadioButton rightRadio = new JRadioButton("Right");
rightRadio.setBounds(620,20,60,20);

radioGroup.add(leftRadio);
radioGroup.add(centerRadio);
radioGroup.add(rightRadio);


//First part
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


//Second part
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
String[] colors ={"White","Black","Blue","Yellow","Navy"};
JComboBox colorArr = new JComboBox(colors);
colorArr.setBounds(110,260,115,20);
JLabel width = new JLabel("Width");
width.setBounds(230,260,115,20);
String[] widths = {"5","6","7","8","9","10"};
JComboBox widthArr = new JComboBox(widths);
widthArr.setBounds(280,260,50,20);
JCheckBox check = new JCheckBox("Transparent background", false);
check.setBounds(370,260,190,15);
JButton butt1 = new JButton("Reset to default");
butt1.setBounds(565,250,150,30);
DefaultListModel model = new DefaultListModel();
JList list = new JList(model);
list.setBorder(BorderFactory.createLineBorder(Color.black));
list.setBounds(10,320,710,200);


//Third part
panel.add(text);
panel.add(textfld);
panel.add(border);
panel.add(color);
panel.add(colorArr);
panel.add(width);
panel.add(widthArr);
panel.add(check);
panel.add(butt1);
panel.add(list);

ChangeListener sliderListener = new ChangeListener(){
			int red_1=0,green_1=0,blue_1=0,red_2=255,green_2=255,blue_2=255;
		    public void stateChanged(ChangeEvent e){
            Object slider = e.getSource();
			if (slider==sliderRed){
			JSlider sliderRed = (JSlider) e.getSource();
            red_1 = sliderRed.getValue();
			list.setForeground(new Color(red_1, green_1, blue_1));	
			}
			if (slider==sliderGreen){
			JSlider sliderGreen = (JSlider) e.getSource();
            green_1 = sliderGreen.getValue();
			list.setForeground(new Color(red_1, green_1, blue_1));
			}
				
			if (slider==sliderBlue){
			JSlider sliderBlue = (JSlider) e.getSource();
            blue_1 = sliderBlue.getValue();
			list.setForeground(new Color(red_1, green_1, blue_1));	
			}
			
			if (slider==sliderRed1){
			JSlider sliderRed1 = (JSlider) e.getSource();
            red_2 = sliderRed1.getValue();
			list.setBackground(new Color(red_2, green_2, blue_2));
			}
			if (slider==sliderGreen1){
			JSlider sliderGreen1 = (JSlider) e.getSource();
            green_2 = sliderGreen1.getValue();
			list.setBackground(new Color(red_2, green_2, blue_2));
			}
				
			if (slider==sliderBlue1){
			JSlider sliderBlue1 = (JSlider) e.getSource();
            blue_2 = sliderBlue1.getValue();
			list.setBackground(new Color(red_2, green_2, blue_2));
			}
			}
            };	
		
				
ActionListener text_fontListener = new ActionListener(){
				String item;		
				public void actionPerformed(ActionEvent e){
                Object fontSet = e.getSource();
				if (fontSet==fonts){
				String item =(String) fonts.getSelectedItem();
				list.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));	
				}
				
				if (fontSet==textfld){	
				model.addElement(textfld.getText()+("\n")); 
				}
				textfld.setText("");
				
				
				if (fontSet==number){
                        if(Integer.valueOf(number.getText())>40){
                            number.setText("40");
                        }
                        else if(Integer.valueOf(number.getText())<6){
                            number.setText("6");
                        }	
				list.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));
				}
				
				if(fontSet==colorArr){
					list.setBorder(BorderFactory.createLineBorder(Color.red));
					
				}
				
			}
            };	
			
ActionListener fontThingsAction = new ActionListener(){
				//int red_2=255,green_2=255,blue_2=255;
				String item;	
				String borderColor;
				int borderWidth;
				public void actionPerformed(ActionEvent f){
                Object fontThings = f.getSource();
				
				if (fontThings==number){
				if(italic.isSelected() && bold.isSelected()){
				list.setFont(new Font(item, Font.ITALIC|Font.BOLD, Integer.valueOf(number.getText())));
				}else if(italic.isSelected() && !bold.isSelected()){
				list.setFont(new Font(item, Font.ITALIC|Font.PLAIN, Integer.valueOf(number.getText())));
				}else if(!italic.isSelected() && bold.isSelected()){
				list.setFont(new Font(item,Font.BOLD, Integer.valueOf(number.getText())));
				}else{
				list.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));	
				}	
				}
				
				
				if (fontThings==bold){
				if(italic.isSelected() && bold.isSelected()){
				list.setFont(new Font(item, Font.ITALIC|Font.BOLD, Integer.valueOf(number.getText())));
				}else if(italic.isSelected() && !bold.isSelected()){
				list.setFont(new Font(item, Font.ITALIC|Font.PLAIN, Integer.valueOf(number.getText())));
				}else if(!italic.isSelected() && bold.isSelected()){
				list.setFont(new Font(item,Font.BOLD, Integer.valueOf(number.getText())));
				}else{
				list.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));	
				}	
				}
				
				if (fontThings==italic){
				if(italic.isSelected() && bold.isSelected()){
				list.setFont(new Font(item, Font.ITALIC|Font.BOLD, Integer.valueOf(number.getText())));
				}else if(italic.isSelected() && !bold.isSelected()){
				list.setFont(new Font(item, Font.ITALIC|Font.PLAIN, Integer.valueOf(number.getText())));
				}else if(!italic.isSelected() && bold.isSelected()){
				list.setFont(new Font(item,Font.BOLD, Integer.valueOf(number.getText())));
				}else{
				list.setFont(new Font(item, Font.PLAIN, Integer.valueOf(number.getText())));	
				}	
				}
				
				
					borderColor=colorArr.getSelectedItem().toString();
					borderWidth=Integer.parseInt(widthArr.getSelectedItem().toString());
					if(borderColor.equals("White")){
                           list.setBorder(BorderFactory.createLineBorder(Color.WHITE, borderWidth));
                    }
                    else if(borderColor.equals("Black")){
							list.setBorder(BorderFactory.createLineBorder(Color.BLACK, borderWidth));
                    }
                    else if(borderColor.equals("Blue")){
                           list.setBorder(BorderFactory.createLineBorder(Color.BLUE, borderWidth));
                    }
                    else if(borderColor.equals("Yellow")){
                           list.setBorder(BorderFactory.createLineBorder(Color.YELLOW, borderWidth));
                    }
                    else if(borderColor.equals("Red")){
                           list.setBorder(BorderFactory.createLineBorder(Color.RED, borderWidth));						   
				    }
					
					
					if(fontThings==butt1){
						list.setFont(new Font("Dialog", Font.PLAIN, 12));
						list.setForeground(Color.black);
						list.setBorder(BorderFactory.createLineBorder(Color.BLACK, borderWidth));
						//list.setHorizontalAlignment(JList.LEFT);
						list.setBackground(Color.white);
					}
					
					if(fontThings==check){
						if(check.isSelected()){
							list.setOpaque(false);
							list.setBackground(new Color(0,0,0,0));	
						}
						else{
							list.setOpaque(true);
							list.setBackground(new Color(255,255,255));
						}
					}
				}
            };	
			
/*leftRadio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent r) {
                model.setHorizontalAlignment(JList.LEFT);
            }
        });
rightRadio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent r) {
                model.setHorizontalAlignment(JList.RIGHT);
            }
        });	
centerRadio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent r) {
                model.setHorizontalAlignment(JList.CENTER);
            }
        });	
*/	

frame.add(panel);
frame.setVisible(true);

sliderRed.addChangeListener(sliderListener);
sliderGreen.addChangeListener(sliderListener);
sliderBlue.addChangeListener(sliderListener);

sliderRed1.addChangeListener(sliderListener);
sliderGreen1.addChangeListener(sliderListener);
sliderBlue1.addChangeListener(sliderListener);

fonts.addActionListener(text_fontListener);
textfld.addActionListener(text_fontListener);
number.addActionListener(text_fontListener);

number.addActionListener(fontThingsAction);
bold.addActionListener(fontThingsAction);
italic.addActionListener(fontThingsAction);
colorArr.addActionListener(fontThingsAction);
widthArr.addActionListener(fontThingsAction);
butt1.addActionListener(fontThingsAction);
check.addActionListener(fontThingsAction);

/*
leftRadio.addActionListener(text_fontListener);
centerRadio.addActionListener(text_fontListener);
rightRadio.addActionListener(text_fontListener);
*/
}
}