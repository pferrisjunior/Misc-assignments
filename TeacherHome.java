import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;


/**
 * This class creates a teacher home screen that displays all the students a teacher is assigned to.
 *
 */
public class TeacherHome implements MouseListener {

    private JPanel panel = new JPanel();
    private JFrame frame = new JFrame();

    private JLabel welcomeLabel = new JLabel();
    private JLabel logoLabel = new JLabel("SuperGrade" );

    private JLabel logoutLabel = new JLabel();
    private JLabel classLabel = new JLabel();
    private String Path;
    private JPanel topPanel = new JPanel(new BorderLayout());
    private JPanel headerPanel = new JPanel(new BorderLayout());
    private JPanel mainPanel = new JPanel(new BorderLayout());

    File studentList;

    String passableUser;

    /**
     *
     * @param user successful teacher user passed from the Login class
     * @throws IOException Throws an error in case of bad input
     */

    TeacherHome(String user)  throws IOException {
        frame.setResizable(true);
        frame.setLayout(new BorderLayout());

        user = user.substring(0,1).toUpperCase() + user.substring(1);

        Path = "src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students";
        Path = System.getProperty("user.dir") + File.separator + Path;
        studentList = new File(Path);
        String[] students = studentList.list();


        passableUser = user;
        welcomeLabel.setBounds(410,100,200,50);
        welcomeLabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));
        welcomeLabel.setText("Welcome " + user);
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);


        logoLabel.setBounds(10,0,400,75);
        logoLabel.setFont(new Font("Comic Sans",Font.BOLD,50 ));


        logoutLabel.setBounds(910,0,50,50);
        logoutLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        logoutLabel.setText("logout  ");
        logoutLabel.setForeground(Color.blue);
        logoutLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutLabel.addMouseListener(this);

        classLabel.setBounds(10,350,200,50);
        classLabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));
        classLabel.setText("ClassList:");


        panel.setBounds(10,400,500,500);
        panel.setLayout(new GridLayout(6,3,10,10));
        panel.setBorder(BorderFactory.createRaisedSoftBevelBorder());


        for(String student : students){
            if (student != null) {
                JLabel label = new JLabel(student);
                label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                label.addMouseListener(new CustomMouseListener());
                panel.add(label);
                panel.validate();
                panel.repaint();
            }
        }


        //Placing all the desired components onto the frame
        topPanel.add(logoLabel, BorderLayout.WEST);
        topPanel.add(logoutLabel, BorderLayout.EAST);

        headerPanel.add(welcomeLabel, BorderLayout.CENTER);

        mainPanel.add(classLabel, BorderLayout.WEST);
        mainPanel.add(panel, BorderLayout.SOUTH);


        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(headerPanel, BorderLayout.CENTER);
        frame.add(mainPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        int height = d.height;
        int width = d.width;
        frame.setSize( width/3 , height/2 );

        frame.setVisible(true);


    }

    /**
     * The logout button will dispose of this window and open a new login window.
     * @param e the event to be processed
     */
    @Override
    public void mouseClicked(MouseEvent e){
        if (e.getSource()==logoutLabel) {
            try {
                frame.dispose();
                Login login = new Login();
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }
        Path = "src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students";
        Path = System.getProperty("user.dir") + File.separator + Path;
        studentList = new File(Path);
        String[] students = studentList.list();

        for(String student : students){
            if (student != null) {
                if (e.getSource().toString().equals(student)){

                        StudentLookup stu = new StudentLookup(student);

                }
            }
        }



    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }


}