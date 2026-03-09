import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.FileNotFoundException;
import java.io.IOException;
/**
 * This class produces the student home screen. It pulls up data from the @GradeCalculator class and displays the
 * overall grade of the student, their gpa, and a letter grade. In addition, the grades are listed out as the average
 * for each assignment type in the panel below. When you hover over each, the color of the label will change, and you
 * can click on the assignment type. A popup showing all of the assignments of that type are displayed.
 *
 *
 */
public class StudentHome implements MouseListener {
   private JPanel panel = new JPanel();
    private JFrame frame = new JFrame();
    private JLabel welcomeLabel = new JLabel();
    private JLabel logoLabel = new JLabel("SuperGrade" );
    private JLabel logoutLabel = new JLabel();
    private JLabel classLabel = new JLabel();
    private JLabel quizLabel = new JLabel();
    private JLabel labLabel = new JLabel();
    private JLabel projectLabel = new JLabel();
    private JLabel testLabel = new JLabel();
    private JLabel finalGradeLabel = new JLabel();
    private JLabel attendanceLabel = new JLabel();
    private JLabel totalGradeLabel = new JLabel();
    private JPanel topPanel = new JPanel(new BorderLayout());
    private JPanel headerPanel = new JPanel(new BorderLayout());
    private JPanel mainPanel = new JPanel(new BorderLayout());
    String passableUser;

    /**
     * @param user This is the successful user passed from the Login class
     * @throws IOException Throws an exception in case of an input error
     */
    StudentHome(String user)  throws IOException {
        frame.setResizable(true);
        frame.setLayout(new BorderLayout());

        user = user.substring(0,1).toUpperCase() + user.substring(1);
        passableUser = user;
        welcomeLabel.setBounds(400,100,200,50);
        welcomeLabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));
        welcomeLabel.setText("Welcome " + user);
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        logoLabel.setBounds(0,0,400,75);
        logoLabel.setFont(new Font("Comic Sans",Font.BOLD,50 ));

        logoutLabel.setBounds(900,0,50,50);
        logoutLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        logoutLabel.setText("logout  ");
        logoutLabel.setForeground(Color.blue);
        logoutLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutLabel.addMouseListener(this);

        GradeCalculator grades = new GradeCalculator(user);
        grades.readGrades();

        classLabel.setBounds(0,350,100,50);
        classLabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));
        classLabel.setText("Grades");

        totalGradeLabel.setBounds(300,350,300,50);
        totalGradeLabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));
        totalGradeLabel.setText("Overall: " + (double) Math.round((grades.getTotalGrade()*100.0)/100.0) + "    " + grades.getGPA() + "   GPA: " + grades.getLetterGrade());
        totalGradeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        quizLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        quizLabel.setText("Quiz grade: " + Math.round(grades.getQuizAverage()*100.0)/100.0);
        quizLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        quizLabel.addMouseListener(this);

        labLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        labLabel.setText("Lab grade: " + grades.getLabAverage());
        labLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labLabel.addMouseListener(this);

        projectLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        projectLabel.setText("Project grade: " + grades.getProjectAverage());
        projectLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        projectLabel.addMouseListener(this);

        testLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        testLabel.setText("Test grade: " + grades.getTestAverage());
        testLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        testLabel.addMouseListener(this);

        finalGradeLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        finalGradeLabel.setText("Final Exam: " + grades.getFinalGrade());
        finalGradeLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        finalGradeLabel.addMouseListener(this);

        attendanceLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        attendanceLabel.setText("Attendance: " + grades.getAttendanceAverage());
        attendanceLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        attendanceLabel.addMouseListener(this);

        panel.setLayout(new GridLayout(6,3,1,5));
        panel.setPreferredSize(new Dimension(300,300));
        panel.setBorder(BorderFactory.createRaisedSoftBevelBorder());
        panel.add(quizLabel);
        panel.add(labLabel);
        panel.add(projectLabel);
        panel.add(testLabel);
        panel.add(finalGradeLabel);
        panel.add(attendanceLabel);

        topPanel.add(logoLabel, BorderLayout.WEST);
        topPanel.add(logoutLabel, BorderLayout.EAST);

        headerPanel.add(welcomeLabel, BorderLayout.CENTER);

        mainPanel.add(classLabel, BorderLayout.WEST);
        mainPanel.add(totalGradeLabel, BorderLayout.CENTER);
        mainPanel.add(panel, BorderLayout.SOUTH);


        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(headerPanel, BorderLayout.CENTER);
        frame.add(mainPanel, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        int h = d.height;
        int w = d.width;
        frame.setSize( w/3 , h/2 );
        frame.setVisible(true);

    }

    /**
     * When an assignment label is clicked, a popup with all of the assignments of that type will be created.
     * @param e the event to be processed
     */
    @Override
    public void mouseClicked(MouseEvent e){
        if(e.getSource()==quizLabel){
            try {
                GradeList list = new GradeList("quiz",passableUser);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }

        } else if (e.getSource()==labLabel) {
            try {
                GradeList list = new GradeList("lab",passableUser);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }

        }
        else if (e.getSource()==projectLabel) {
            try {
                GradeList list = new GradeList("project", passableUser);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if (e.getSource()==testLabel) {
            try {
                GradeList list = new GradeList("test", passableUser);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if (e.getSource()==finalGradeLabel) {
            try {
                GradeList list = new GradeList("final", passableUser);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if (e.getSource()==attendanceLabel) {
            try {
                GradeList list = new GradeList("attendance", passableUser);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if (e.getSource()==logoutLabel) {
            try {
                frame.dispose();
                Login login = new Login();
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    /**
     * When a mouse hovers over one of the assignment labels, the label becomes cyan
     * @param e the event to be processed
     */
    @Override
    public void mouseEntered(MouseEvent e) {
        if(e.getSource()==quizLabel){
            quizLabel.setForeground(Color.cyan);

        } else if (e.getSource()==labLabel) {
            labLabel.setForeground(Color.cyan);

        }
        else if (e.getSource()==projectLabel) {
            projectLabel.setForeground(Color.cyan);
        }
        else if (e.getSource()==testLabel) {
            testLabel.setForeground(Color.cyan);
        }
        else if (e.getSource()==finalGradeLabel) {
            finalGradeLabel.setForeground(Color.cyan);
        }
        else if (e.getSource()==attendanceLabel) {
            attendanceLabel.setForeground(Color.CYAN);
        }

    }

    /**
     * When a mouse leaves the label boundary, the color of the label becomes black
     * @param e the event to be processed
     */
    @Override
    public void mouseExited(MouseEvent e) {
        if(e.getSource()==quizLabel){
            quizLabel.setForeground(Color.black);

        } else if (e.getSource()==labLabel) {
            labLabel.setForeground(Color.black);
        }
        else if (e.getSource()==projectLabel) {
            projectLabel.setForeground(Color.black);
        }
        else if (e.getSource()==testLabel) {
            testLabel.setForeground(Color.black);
        }
        else if (e.getSource()==finalGradeLabel) {
            finalGradeLabel.setForeground(Color.black);
        }
        else if (e.getSource()==attendanceLabel) {
            attendanceLabel.setForeground(Color.black);
        }
    }

}
