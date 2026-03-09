import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;

/**
 * This class allows for multiple MouseListener actions can be used within the same class. This one also allows me to
 * dynamically allocate a listener to labels in TeacherHome
 */
public class CustomMouseListener implements MouseListener {
    String Path;
    File studentList;

    /**
     *  This brings up the grades of the student clicked on in TeacherHome
     *
     * @param e the event to be processed
     */
    @Override
    public void mouseClicked(MouseEvent e){
        Path = "src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students";
        Path = System.getProperty("user.dir") + File.separator + Path;
        studentList = new File(Path);
        String[] students = studentList.list();

        for(String student : students) {
            if (student != null) {
                JLabel label = (JLabel) e.getSource();
                String string = label.getText();

                if (string.equals(student)) {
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
        JLabel label = (JLabel) e.getSource();
        label.setForeground(Color.cyan);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        JLabel label = (JLabel) e.getSource();
        label.setForeground(Color.black);
    }
}
