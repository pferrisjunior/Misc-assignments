import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * this class produces a popup that allows the user to create a new user and assign them a permission.
 */
public class AddUser implements ActionListener {
    String s;
    File filePass = new File("src\\passwords.txt");
    File filePerm = new File("src\\Permissions.txt");
    BufferedReader br = new BufferedReader(new FileReader(filePass));

    PrintWriter printWriterPass = new PrintWriter(new FileWriter("src\\passwords.txt", true), true);
    PrintWriter printWriterPerm = new PrintWriter(new FileWriter("src\\Permissions.txt", true), true);
    
    String userPath;

    JFrame frame = new JFrame();
    JLabel messageLabel = new JLabel("To Add a user Fill out the following" );
    JButton addUserButton = new JButton();
    JTextField user = new JTextField();
    JTextField pass = new JTextField();
    String perm;
    String [] options = {"Student", "Teacher", "Administrator"};
    String values[] = {"Info","Quiz","Lab","Project","Test","Final","Attendance"};
    JComboBox permBox = new JComboBox(options);
    JLabel userlabel = new JLabel("User");
    JLabel passlabel = new JLabel("Password");
    AddUser() throws IOException {
        addUserButton.setFocusable(false);
        addUserButton.setBounds(200, 250, 100, 25);
        addUserButton.setText("Submit");
        addUserButton.addActionListener(this);

        perm = "s";
        permBox.addActionListener(e -> perm = (String) permBox.getSelectedItem());
        permBox.setBounds(200, 200,100,25);

        userlabel.setBounds(75, 100, 75, 25);
        passlabel.setBounds(75, 150, 75, 25);
        messageLabel.setBounds(110, 300, 400, 25);
        messageLabel.setFont(new Font("Comic Sans", Font.BOLD, 15));

        user.setBounds(150, 100, 200, 25);
        pass.setBounds(150, 150, 200, 25);


        frame.add(permBox);
        frame.add(addUserButton);
        frame.add(user);
        frame.add(pass);
        frame.add(userlabel);
        frame.add(passlabel);
        frame.add(messageLabel);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==addUserButton){
            String userString = user.getText();
            userString = userString.substring(0,1).toUpperCase() + userString.substring(1);
            while(true){
                try {
                    if (null == (s = br.readLine())) break;
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                if(s.contains(user.getText())){
                    messageLabel.setForeground(Color.RED);
                    messageLabel.setText("UserName is unavailable");
                    break;
                }
            }


                printWriterPass.append("\nUser: " + user.getText());
                printWriterPass.append("\nPassword: " + pass.getText());
                printWriterPerm.append("\nUser: " + user.getText());
                printWriterPerm.append("\nPermission: " + perm.toLowerCase().charAt(0));

                if (perm.toLowerCase().charAt(0)== 's') {
                    userPath = String.format("src" + File.separator + "BrownElementarySchool" + File.separator + "Students" + File.separator + "%s", userString);
                    userPath = System.getProperty("user.dir") + File.separator + userPath;
                    Path path = Paths.get(userPath);
                    if (!Files.exists(path)) {
                        try {
                            Files.createDirectories(path);
                            for(String assignment: values) {
                                Path path2 = Paths.get(String.format(userPath +  File.separator +"%s.txt",assignment));
                                Files.createFile(path2);
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
                else if (perm.toLowerCase().charAt(0)== 't') {
                    userPath = String.format("src" + File.separator + "BrownElementarySchool" + File.separator + "Teachers" + File.separator + "%s", userString);
                    userPath = System.getProperty("user.dir") + File.separator + userPath;
                    Path path = Paths.get(userPath);
                    if (!Files.exists(path)) {
                        try {
                            Files.createDirectories(path);
                            Path path2 = Paths.get(userPath +"info.txt");
                            Files.createFile(path2);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
                messageLabel.setForeground(Color.GREEN);
                messageLabel.setText("Success");
                printWriterPass.close();
                printWriterPerm.close();

                frame.dispose();


        }
    }
}
