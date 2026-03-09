import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

public class StudentLookup implements ActionListener {
    JFrame frame = new JFrame();
    JLabel userlabel = new JLabel();
    JLabel totalGradeLabel = new JLabel();
    JPanel topPanel = new JPanel(new BorderLayout());
    JPanel bottomPanel = new JPanel(new BorderLayout());
    JButton addAssignment = new JButton("Add Assignment");
    JButton removeAssignment = new JButton("Remove Assignment");
    String stud;
    StudentLookup(String student) {
        stud = student;
        frame.setLayout(new BorderLayout());
        frame.setResizable(true);

        GradeCalculator grades = new GradeCalculator(student);
        grades.readGrades();
        userlabel.setText("Student: " + student);
        userlabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));

        totalGradeLabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));
        totalGradeLabel.setText("Overall: " + (double) Math.round((grades.getTotalGrade()*100.0)/100.0) + "    " + grades.getGPA() + "   GPA: " + grades.getLetterGrade());
        totalGradeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        addAssignment.setFocusable(false);
        addAssignment.setText("Add assignment");
        addAssignment.addActionListener(this);

        removeAssignment.setFocusable(false);
        removeAssignment.setText("Remove Assignment");
        removeAssignment.addActionListener(this);

        topPanel.add(userlabel, BorderLayout.WEST);
        topPanel.add(totalGradeLabel, BorderLayout.CENTER);
        bottomPanel.add(addAssignment, BorderLayout.WEST);
        bottomPanel.add(removeAssignment, BorderLayout.EAST);
        
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        int height = d.height;
        int width = d.width;
        frame.setSize( width/3 , height/5 );
        frame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==addAssignment){
            try {
                AssignmentCreator ac = new AssignmentCreator(stud);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if(e.getSource()==removeAssignment){
            try {
                AssignmentExterminator ae = new AssignmentExterminator(stud);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }

    }
}
