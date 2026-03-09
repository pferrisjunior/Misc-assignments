import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class AssignmentExterminator implements ActionListener, MouseListener {
    String userPath;
    String assignmentType;
    String passableUser;
    JPanel panel = new JPanel();
    JFrame frame = new JFrame();
    JLabel messageLabel = new JLabel("Select an assignment type to delete" );
    String[] values = {"Quiz","Lab","Project","Test","Final","Attendance"};
    JComboBox type = new JComboBox(values);
    JButton submitButton = new JButton("Submit");
    JButton secondButton = new JButton("Submit");
    Scanner scan;
    String assignment;
    private String temp;


    AssignmentExterminator(String student) throws IOException {
        passableUser = student;
        GradeCalculator grades = new GradeCalculator(student);

        submitButton.setFocusable(false);
        submitButton.setBounds(200, 250, 100, 25);
        submitButton.setText("Submit");
        submitButton.addActionListener(this);

        secondButton.setFocusable(false);
        secondButton.setBounds(200, 250, 100, 25);
        secondButton.setText("Submit");
        secondButton.addActionListener(this);

        panel.setBounds(0,0,400,220);
        panel.setLayout(new GridLayout(2,6,1,5));
        panel.setBorder(BorderFactory.createRaisedSoftBevelBorder());


        messageLabel.setBounds(110, 300, 400, 25);
        messageLabel.setFont(new Font("Comic Sans", Font.BOLD, 15));

        assignmentType = "Quiz";
        type.addActionListener(e -> assignmentType = (String) type.getSelectedItem());
        type.setBounds(200, 200,100,25);

        frame.add(type);
        frame.add(submitButton);
        frame.add(messageLabel);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submitButton) {
            frame.remove(submitButton);
            frame.add(secondButton);
            userPath = String.format("src" + File.separator + "BrownElementarySchool" + File.separator + "Students" + File.separator + "%s" + File.separator + "%s.txt", passableUser, assignmentType);
            userPath = System.getProperty("user.dir") + File.separator + userPath;
            try {
                readFile(userPath);
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
            messageLabel.setText("Select assignment to remove");
            frame.remove(type);
            frame.add(panel);
            frame.validate();
            frame.repaint();

        }
        else if (e.getSource() == secondButton){
            userPath = String.format("src" + File.separator + "BrownElementarySchool" + File.separator + "Students" + File.separator + "%s" + File.separator + "%s.txt", passableUser, assignmentType);
            userPath = System.getProperty("user.dir") + File.separator + userPath;
            String altPath = String.format("src" + File.separator + "BrownElementarySchool" + File.separator + "Students" + File.separator + "%s" + File.separator + "%s temp", passableUser, assignmentType);
            altPath = System.getProperty("user.dir") + File.separator + altPath;
            try {

                File inputFile = new File(userPath);
                File tempFile = new File(altPath);

                scan = new Scanner(inputFile);
                BufferedWriter writer = new BufferedWriter(new FileWriter(altPath, true));;


                while (scan.hasNextLine()) {
                    temp = scan.nextLine().strip();
                    if (temp.length()>0){
                    String[] passer = temp.split(":");
                    if (!passer[0].equals(assignment)) {
                        writer.write(temp);

                        }
                    }
                }
                scan.close();
                writer.close();

                Files.move(tempFile.toPath(), inputFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

                frame.dispose();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }


        }
    } public void mouseClicked(MouseEvent e){
        JLabel label = (JLabel) e.getSource();
        assignment = label.getText();
        messageLabel.setText("You have selected:" + assignment);

    }
    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        JLabel label = (JLabel) e.getSource();
        label.setForeground(Color.cyan);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        JLabel label = (JLabel) e.getSource();
        label.setForeground(Color.black);
    }

    /**
     * This function is adapted to scan for the assignments in the Student's file of X type and to create labels
     * which are added to a panel for the user to select.
     * @param userPath user pathway for the selected student
     * @throws FileNotFoundException Checks if the file is present
     */
        private void readFile (String userPath) throws FileNotFoundException {
            try {
                scan = new Scanner(new File(userPath));
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
            while (scan.hasNextLine()) {
                temp = scan.nextLine().strip();
                String[] pass = temp.split(":");
                JLabel label = new JLabel(pass[0]);
                label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                label.addMouseListener(this);
                panel.add(label);
                panel.validate();
                panel.repaint();
            }
            scan.close();
        }


}