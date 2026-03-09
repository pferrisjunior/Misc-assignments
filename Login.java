import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

/**
 *
 *   This Class is created to produce a prompt for a username and password from the user.
 *   These are then used to attempt to login the user. If the password and username are wrong you will be prompted.
 *
 */
public class Login implements ActionListener {
    File permissions = new File(System.getProperty("user.dir") + File.separator + "src"+ File.separator + "Permissions.txt");
    private Scanner reader;
    private String s;
    private String u;
    private char p;

    private char perms;
    int counter = 0;
    JFrame frame = new JFrame();
    JButton loginButton = new JButton("Login");
    JTextField user = new JTextField();
    JPasswordField pass = new JPasswordField();
    JLabel userlabel = new JLabel("User");
    JLabel passlabel = new JLabel("Password");
    JLabel messageLabel = new JLabel("Please Login!");
    JLabel titleLabel = new JLabel("Welcome to SuperGrading");

    HashMap userPassword;
    HashMap<String, Character> userPermission = new HashMap<>();

    Login() throws FileNotFoundException {


        UserPassword userpass = new UserPassword();
        try {
            reader = new Scanner(permissions);
        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);
        }
        while (reader.hasNext()) {
            s = reader.nextLine().toLowerCase();
            if (s.contains("user:".toLowerCase())) {
                u = s.replace("user:", "").strip();
            }
            if (s.contains("permission:".toLowerCase())) {
                p = s.replace("permission:", "").strip().toLowerCase().charAt(0);

            }
            if (u!= null){
                userPermission.put(u,p);

            }
        }

        userPassword = userpass.getLogin();

        loginButton.setFocusable(false);
        loginButton.setBounds(200, 200, 100, 25);
        loginButton.addActionListener(this);

        userlabel.setBounds(75, 100, 75, 25);
        passlabel.setBounds(75, 150, 75, 25);
        messageLabel.setBounds(200, 250, 250, 35);
        messageLabel.setFont(new Font("Comic Sans", Font.BOLD, 15));
        titleLabel.setBounds(150,25,250,35);
        titleLabel.setFont(new Font("Comic Sans", Font.BOLD, 15));

        user.setBounds(150, 100, 200, 25);
        pass.setBounds(150, 150, 200, 25);

        frame.add(titleLabel);
        frame.add(loginButton);
        frame.add(user);
        frame.add(pass);
        frame.add(userlabel);
        frame.add(passlabel);
        frame.add(messageLabel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Color.LIGHT_GRAY);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.getRootPane().setDefaultButton(loginButton);


    }


    /**
     * This is the login action. The data from user and pass are sent into the hashmap to be checked for a matching key
     * and then a matching password. IF they match, the permission of the user is checked and then a home page is created
     * for that user based on permission. The user has 5 attempts to login before they are locked out. This is just a sample
     * feature and is cleared when the application is restarted.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == loginButton){
            String id = user.getText().toLowerCase();
            String password = String.valueOf(pass.getPassword());
            if(userPassword.containsKey(id)){
                if(userPassword.get(id).equals(password)) {
                    messageLabel.setForeground(Color.GREEN);
                    messageLabel.setText("SUCCESS");
                    frame.dispose();
                    switch (userPermission.get(id)) {
                        case ('s'):
                            try {
                                StudentHome welcome = new StudentHome(id);
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                            break;
                        case('t'):
                            try {
                                TeacherHome welcome = new TeacherHome(id);
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                            break;
                        case ('a'):
                            try {
                                AdminHome welcome = new AdminHome(id);
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                            break;
                        }
                    }

                else{
                        messageLabel.setForeground(Color.RED);
                        messageLabel.setText("UserName or Password is incorrect");
                        counter++;
                        if (counter >= 5){
                            user.setEnabled(false);
                            pass.setEnabled(false);
                            messageLabel.setText("Please contact an admin to login");

                        }
                }
            }
            else{
                messageLabel.setForeground(Color.RED);
                messageLabel.setText("UserName or Password is incorrect");
            }
        }
    }
}
