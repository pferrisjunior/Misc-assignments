import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;



/**
 * This class creates a popup window of an assignment type for the associated student.
 *  the class knows the assignment type based on the label clicked by the student in the
 *  StudentHome window.
 */
public class GradeList {
    private JFrame frame = new JFrame();
    private JTable table;
    ArrayList<String> assignmentName = new ArrayList<>();
    ArrayList<String> assignmentGrade = new ArrayList<>();
    private String temp;
    private String Path;
    private File file;
    Scanner scan;

    GradeList(String assignment, String student) throws FileNotFoundException {
        GradeCalculator grades = new GradeCalculator(student);

        switch(assignment){
            case "quiz":
                Path = String.format("src\\BrownElementarySchool\\Students\\%s\\Quiz.txt", student);
                readFile(Path);
                break;

            case "lab":
                Path = String.format("src\\BrownElementarySchool\\Students\\%s\\Lab.txt", student);
                readFile(Path);
                break;

            case "project":
                Path = String.format("src\\BrownElementarySchool\\Students\\%s\\Project.txt", student);
                readFile(Path);
                break;

            case "test":
                Path = String.format("src\\BrownElementarySchool\\Students\\%s\\Test.txt", student);
                readFile(Path);
                break;

            case "final":
                Path = String.format("src\\BrownElementarySchool\\Students\\%s\\Final.txt", student);
                readFile(Path);
                break;

            case "attendance":
                Path = String.format("src\\BrownElementarySchool\\Students\\%s\\Attendance.txt", student);
                readFile(Path);
                break;

            default:
                frame.add(new JLabel("NO GRADES FOUND"));
                break;
        }
        ArrayList<ArrayList<String>> array = new ArrayList<ArrayList<String>>();
        array.add(assignmentName);
        array.add(assignmentGrade);


        String[][] arr = new String[array.size()][];
        for (int i = 0; i < array.size(); i++) {
            ArrayList<String> row = array.get(i);
            arr[i] = row.toArray(new String[row.size()]);
        }
        String[][] reversedArr = reverseRowsAndColumns(arr);

        String[] title = {"assignment", "Grade"};
        table = new JTable(reversedArr, title);


        frame.setDefaultCloseOperation(frame.DISPOSE_ON_CLOSE);
        frame.setSize(400,400);
        frame.setLayout(new BorderLayout());
        frame.add(table.getTableHeader(), BorderLayout.PAGE_START);
        frame.add(table, BorderLayout.CENTER);
        frame.setVisible(true);

    }

    /**
     * This method reads data from a file and stores the value to the left of the ":" in pass[0] and the data remaining
     * to pass[1]. IF the data is properly formatted in our files, this leaves the assignment name on the left and the
     * grade for the assignment on the right and places them in the array where they can then be easily added to an
     * arraylist
     * @param Path
     * @throws FileNotFoundException
     */
    private void readFile(String Path) throws FileNotFoundException {

        scan = new Scanner(new File(Path));
        while (scan.hasNextLine()){
            temp = scan.nextLine().strip();
            String[] pass = temp.split(":");
            assignmentName.add(pass[0]);
            assignmentGrade.add(pass[1]);
        }
    }

    /**
     * This method is used to help orient the array of data as desired.
     * @param arr
     * @return
     */
    private static String[][] reverseRowsAndColumns(String[][] arr) {
        int numRows = arr.length;
        int numCols;
        if (numRows > 0) numCols = arr[0].length;
        else numCols = 0;

        String[][] reversedArr = new String[numCols][numRows];

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                reversedArr[j][i] = arr[i][j];
            }
        }

        return reversedArr;
    }
}
