import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

/**
 * This class accesses the selected student's assignments and lets the Teacher put in brand new assignments
 */
public class AssignmentCreator implements ActionListener {
    String userPath;
    String assignmentType;
    String passableUser;
    JFrame frame = new JFrame();
    JLabel messageLabel = new JLabel("Create a new assignment for this student" );
    JLabel assignmentLabel = new JLabel("Assignment Name: ");
    JLabel gradeLabel = new JLabel("Grade: ");
    
    JTextField assignment = new JTextField();
    JTextField grade = new JTextField();
    String values[] = {"Quiz","Lab","Project","Test","Final","Attendance"};
    JComboBox type = new JComboBox(values);
    JButton submitButton = new JButton("Submit");
    
    
    AssignmentCreator(String student) throws IOException {
        passableUser = student;
        submitButton.setFocusable(false);
        submitButton.setBounds(200, 250, 100, 25);
        submitButton.setText("Submit");
        submitButton.addActionListener(this);

        assignmentLabel.setBounds(75, 100, 75, 25);
        gradeLabel.setBounds(75, 150, 75, 25);
        messageLabel.setBounds(110, 300, 400, 25);
        messageLabel.setFont(new Font("Comic Sans", Font.BOLD, 15));
        
        assignmentType = "Quiz";
        type.addActionListener(e -> assignmentType = (String) type.getSelectedItem());
        type.setBounds(200, 200,100,25);

        assignment.setBounds(150, 100, 200, 25);
        grade.setBounds(150, 150, 200, 25);
        
        frame.add(type);
        frame.add(submitButton);
        frame.add(assignment);
        frame.add(grade);
        frame.add(assignmentLabel);
        frame.add(gradeLabel);
        frame.add(messageLabel);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setVisible(true);
        
    }
    @Override
    public void actionPerformed(ActionEvent e){

         if(e.getSource()==submitButton){
            userPath = String.format("src" + File.separator + "BrownElementarySchool" + File.separator + "Students" + File.separator + "%s" + File.separator + "%s.txt", passableUser,assignmentType );
            userPath = System.getProperty("user.dir") + File.separator + userPath;
            try {
                PrintWriter printWriterPass = new PrintWriter(new FileWriter(userPath, true), true);
                printWriterPass.append("\n" + assignment.getText() + ": " + grade.getText());
                printWriterPass.close();
                frame.dispose();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

        }

    }
}
