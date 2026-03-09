import java.awt.event.*;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * This class and function are designed to be used by an administrator so that they can add a new user or delete
 * an old one. This user has not been established to do anything to assignments.
 *
 *
 */
public class AdminHome implements ActionListener, MouseListener{

    private JLabel logoutLabel = new JLabel();
    //File file = new File("");
    private JPanel panel = new JPanel();
    private JFrame frame = new JFrame();
    private JLabel welcomeLabel = new JLabel("SupergGrade" );
    private JButton addUserButton = new JButton();

    private JLabel logoLabel = new JLabel("SuperGrade" );


    AdminHome(String user) throws IOException {

        user = user.substring(0,1).toUpperCase() + user.substring(1);
        welcomeLabel.setBounds(410,100,200,50);
        welcomeLabel.setFont(new Font("Comic Sans",Font.PLAIN,25 ));
        welcomeLabel.setText("Welcome " + user);

        logoLabel.setBounds(10,0,400,75);
        logoLabel.setFont(new Font("Comic Sans",Font.BOLD,50 ));

        logoutLabel.setBounds(900,0,50,50);
        logoutLabel.setFont(new Font("Comic Sans",Font.PLAIN,15 ));
        logoutLabel.setText("logout  ");
        logoutLabel.setForeground(Color.blue);
        logoutLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutLabel.addMouseListener(this);

        addUserButton.setBounds(10,0,100,25 );
        addUserButton.setFocusable(false);
        addUserButton.setText("Add User");
        addUserButton.addActionListener(this);

        panel.setBounds(10,500,500,500);
        panel.setLayout(new GridLayout(4,3,10,10));
        panel.setBorder(BorderFactory.createRaisedSoftBevelBorder());
        panel.add(addUserButton);

        frame.add(panel);
        frame.add(logoLabel);
        frame.add(logoutLabel);
        frame.add(welcomeLabel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000,1000);
        frame.setLayout(null);
        frame.setVisible(true);

    }

    /**
     * When the user clicks the add user button, a popup is created to add a new user.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==addUserButton){
            try {
                AddUser adduser = new AddUser();
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }

    }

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


    }
    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if(e.getSource()==logoutLabel) {
            logoutLabel.setForeground(Color.cyan);
        }
    }


    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource() == logoutLabel) {
            logoutLabel.setForeground(Color.blue);

        }
    }

}
