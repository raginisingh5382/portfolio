import javax.swing.*;
public class swing_login extends JFrame {
    JLabel l1,l2,l3,l4;
    JTextField t1,t2;
    JButton b1,b2;
    swing_login(String s1)
    {
    super(s1);
    }
    swing_login()
    {
          
    }
    void setComponents()
    {
        l1 =new JLabel("welcome to java");
        l2= new JLabel("username");
        l3= new JLabel("password");
        l4=new JLabel();
        t1=new JTextField();
        t2=new JTextField();
        b1=new JButton("login");
        b2=new JButton("clear");
        setLayout(null);
        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        l1.setBounds(250,50,300,30);
        l2.setBounds(100,200,100,30);
        l3.setBounds(100,350,100,30);
        l4.setBounds(100,550,100,30);
        t1.setBounds(350,200,100,30);
        t2.setBounds(350,350,100,30);
        b1.setBounds(200,450,100,30);
        b2.setBounds(400,450,100,30);
        
    }
    public static void main(String[] args) {
        swing_login j1=new swing_login("welcome to facebook");
        j1.setVisible(true);
        j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j1.setSize(500,500);
        j1.setComponents();
    }
}
