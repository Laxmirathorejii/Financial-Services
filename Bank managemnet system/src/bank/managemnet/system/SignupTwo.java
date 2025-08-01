
package bank.managemnet.system;

import java.util.*;
import java.awt.*;
import javax.swing.*;

import java.awt.event.*;
import static java.lang.Math.random;
public class SignupTwo extends JFrame implements ActionListener{
   
    JTextField pan,aadhar;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox religion,category,occupation,education,income;
    String formno;
    
SignupTwo( String formno )
{  this.formno = formno;
    setLayout(null);
    
    setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
   
    
     JLabel additionalDetails = new JLabel("Page 2: Additional Deatils");
    additionalDetails .setFont(new Font("Raleway",Font.BOLD,22));
    additionalDetails .setBounds(290,80,500,30);
    add(additionalDetails);
    
     JLabel name = new JLabel("Religion:");
    name.setFont(new Font("Raleway",Font.BOLD,22));
    name.setBounds(100,140,200,30);
    add(name);
    
    String valReligion[]= {"Hindu","Muslim","Sikh","Christian","Other"};
     religion = new JComboBox(valReligion);
     religion.setBounds(300,140,500,30);
     religion.setBackground(Color.white);
    add(religion);
    
    
    
    
     JLabel fname = new JLabel(" Category:");
    fname.setFont(new Font("Raleway",Font.BOLD,22));
    fname.setBounds(93,190,200,30);
    add(fname);
    
    String valCategory[]= {"General","OBC","SC","ST","Other"};
     category = new JComboBox(valCategory);
    category.setBounds(300,190,500,30);
     religion.setBackground(Color.white);
    add(category);
   
    JLabel dob = new JLabel("Income: ");
    dob.setFont(new Font("Raleway",Font.BOLD,22));
    dob.setBounds(100,240,200,30);
    add(dob);
    
      String valIncome[]= {"Null","<1,50,000","<2,50,0000","<5,00,000","upto 10,00,000"};
    income = new JComboBox(valIncome);
    income.setBounds(300,240,500,30);
     income.setBackground(Color.white);
    add(income);
    
    
   
    JLabel gender = new JLabel("Educational ");
    gender.setFont(new Font("Raleway",Font.BOLD,22));
    gender.setBounds(100,290,200,30);
    add(gender);
    
     JLabel email = new JLabel("Qualification: ");
    email.setFont(new Font("Raleway",Font.BOLD,22));
    email.setBounds(100,315,200,30);
    add(email);
    
     String educationValues[]= {"Non Graduation","Graduate","Post Graduation","Doctrate","Other"};
     education = new JComboBox(educationValues);
    education.setBounds(300,315,500,30);
     education.setBackground(Color.white);
    add(education);
    
    
     
    
     JLabel marital = new JLabel("Occupation: ");
    marital.setFont(new Font("Raleway",Font.BOLD,22));
    marital.setBounds(100,390,200,30);
    add(marital);
    
    String occupationValues[]= {"Salaried","Self-Employed","Bussiness","Student","Retired","Other"};
    occupation = new JComboBox(occupationValues);
    occupation.setBounds(300,390,500,30);
     occupation.setBackground(Color.white);
    add(occupation);
     
    
     JLabel address = new JLabel("PAN Number: ");
    address.setFont(new Font("Raleway",Font.BOLD,22));
    address.setBounds(100,440,200,30);
    add(address);
    
     pan= new JTextField();
    pan.setFont(new Font("Railway",Font.BOLD,14));
    pan.setBounds(300,440,500,30);
    add(pan);
    
    JLabel city = new JLabel("Aadhar Number: ");
   city.setFont(new Font("Raleway",Font.BOLD,22));
   city.setBounds(100,490,200,30);
    add(city);
    
     aadhar= new JTextField();
     aadhar.setFont(new Font("Railway",Font.BOLD,14));
    aadhar.setBounds(300,490,500,30);
    add(aadhar);
    
     JLabel state = new JLabel("Senior Citizen: ");
  state .setFont(new Font("Raleway",Font.BOLD,22));
  state .setBounds(100,540,200,30);
    add(state );
    
      syes = new JRadioButton("Yes");
    syes .setBounds(300,540,100,30);
    syes .setBackground(Color.white);
    add(syes );

     sno = new JRadioButton("No");
     sno .setBounds(450,540,120,30);
     sno.setBackground(Color.white);
     add(sno);
     
       ButtonGroup maritalgroup= new ButtonGroup();
    maritalgroup.add(syes);
    maritalgroup.add(sno);
  
  
     JLabel pincode = new JLabel("Exisiting Account: ");
  pincode .setFont(new Font("Raleway",Font.BOLD,22));
 pincode .setBounds(100,590,200,30);
    add(pincode );
    
      eyes = new JRadioButton("Yes");
    eyes .setBounds(300,590,100,30);
    eyes .setBackground(Color.white);
    add(eyes );

     eno = new JRadioButton("No");
     eno .setBounds(450,590,120,30);
     eno.setBackground(Color.white);
     add(eno);
     
       ButtonGroup group= new ButtonGroup();
    group.add(eyes);
    group.add(eno);
    
    next = new  JButton("Next");
    next.setBackground(Color.BLACK);
    next.setForeground(Color.white);
    next.setFont(new Font("Raleway",Font.BOLD,14));
    next.setBounds(620,660,80,30);
    next.addActionListener(this);
    add(next);
 
    getContentPane().setBackground(Color.WHITE);
setSize(850,800);
setLocation(350,10);
setVisible(true);
}
public void actionPerformed(ActionEvent ae)
{
  
    String sreligion =(String)religion.getSelectedItem();
    String scategory =(String)category.getSelectedItem();
   String sincome =(String)income.getSelectedItem();
   String seducation =(String)education.getSelectedItem();
   String soccupation =(String)occupation.getSelectedItem();
   
    String seniorcitizen = null;
    if(syes.isSelected())
    {
        seniorcitizen = "Yes";
        
    }
    else if(sno.isSelected())
    {
        seniorcitizen = "No";
    }
    
     String exisitingaccount = null;
    if(eyes.isSelected())
    {
        exisitingaccount = "Yes";
        
    }
    else if(eno.isSelected())
    {
        exisitingaccount = "No";
    }
   
    String span = pan.getText();
    String saadhar = aadhar.getText();
    
    
    try{
      
            Conn c = new Conn();
            String query = "insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+exisitingaccount+"')";
           c.s.executeUpdate(query);
           
           setVisible(false);
           new SignupThree(formno).setVisible(true);
                 
        }
    catch(Exception e)
    {
       System.out.println(e); 
    }
}

    
    public static void main(String args[])
    {
       new SignupTwo("");
       
    
}
}

