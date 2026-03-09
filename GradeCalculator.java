

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static java.lang.Double.valueOf;

/**
 * This class is used to calculate the grades of a student based on the information stored in the associated files.
 * this class generates grades for each assignment type as well as an overall grade for the Student.
 * A GPA is also generated for the student based on that overall grade
 */
public class GradeCalculator {
	
	private ArrayList<Double> quizGrades = new ArrayList<Double>();//ArrayList to store quiz grades
    private ArrayList<Double> labGrades = new ArrayList<Double>();//ArrayList to store all lab grades
    private ArrayList<Double> projectGrade = new ArrayList<Double>();
    private ArrayList<Double> testGrade = new ArrayList<Double>();
    private double finalGrade = 0;
    private ArrayList<Double> attendanceGrade = new ArrayList<Double>();
    
    private String firstName = "";
    private String lastName = "";
    private int ID = 0;
    private char permissions = ' ';
    private String Path;
    private String temp;
    private Scanner scan;
    ArrayList<Double> assignmentGrade;
  
    private String student = "";

    /**
     * This takes in the student name and grabs the grades the assignment files associated with that student
     * @param student The student sent from the StudentHome class.
     */
	public GradeCalculator(String student) {//Constructor, storing the entered student name into the student variable
    	this.student = student;
    }
	//String off all of the Files in each students folder
    String values[] = {"Info","Quiz","Lab","Project","Test","Final","Attendance"};
    
    /**
     * Reads the grades off of all of the files and inputs them into the variable declared above
     */
    public void readGrades() {//imports grades off files into variables
	    for (String value : values) {
	    	try {//for FileNotFoundException
		        switch (value) {
		            case "Info"://reads off the info file in the student folder
                        Path = String.format("src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students"+ File.separator + "%s"+ File.separator + "Info.txt", student);
                        Path = System.getProperty("user.dir") + File.separator + Path;

		                
		                scan = new Scanner(new File(Path));
		                while (scan.hasNext()) {
		    	            firstName = scan.next();
		    	            lastName = scan.next();
		    	            //ID = iScan.nextInt();
		                }
		                scan.close();
		                break;
		            case "Quiz"://reads off the quiz file in the student folder
                        Path = String.format("src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students"+ File.separator + "%s"+ File.separator + "Quiz.txt", student);
                        Path = System.getProperty("user.dir") + File.separator + Path;
		                scan = new Scanner(new File(Path));
		                while (scan.hasNextLine()) {
                            temp = scan.nextLine();
                            if (temp.length() > 0) {
                                String[] pass = temp.split(":");
                                quizGrades.add(valueOf(pass[1]));
                            }
                        }
		                scan.close();
		                break;
		            case "Lab"://reads off the lab file in the student folder
                        Path = String.format("src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students"+ File.separator + "%s"+ File.separator + "Lab.txt", student);
                        Path = System.getProperty("user.dir") + File.separator + Path;
                        scan = new Scanner(new File(Path));
                        while (scan.hasNextLine()) {
                            temp = scan.nextLine();
                            if (temp.length() > 0) {
                                String[] pass = temp.split(":");
                                labGrades.add(valueOf(pass[1]));
                            }
                        }
                        scan.close();
                        break;
		            case "Project"://reads off the project file in the student folder
                        Path = String.format("src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students"+ File.separator + "%s"+ File.separator + "Project.txt", student);
                        Path = System.getProperty("user.dir") + File.separator + Path;
                        scan = new Scanner(new File(Path));
                        while (scan.hasNextLine()) {
                            temp = scan.nextLine();
                            if (temp.length() > 0) {
                                String[] pass = temp.split(":");
                                projectGrade.add(valueOf(pass[1]));
                            }
                        }
                        scan.close();
                        break;
		            case "Test"://reads off the midterm file in the student folder
                        Path = String.format("src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students"+ File.separator + "%s"+ File.separator + "Test.txt", student);
                        Path = System.getProperty("user.dir") + File.separator + Path;
                        scan = new Scanner(new File(Path));
                        while (scan.hasNextLine()) {
                            temp = scan.nextLine();
                            if (temp.length() > 0) {
                                String[] pass = temp.split(":");
                                testGrade.add(valueOf(pass[1]));
                            }
                        }
                        scan.close();
                        break;
		            case "Final"://reads off the final file in the student folder
		            	Path = String.format("src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students"+ File.separator + "%s"+ File.separator + "Final.txt", student);
                        Path = System.getProperty("user.dir") + File.separator + Path;
                        System.out.println(Path);
                        scan = new Scanner(new File(Path));
                        while (scan.hasNextLine()) {
                            temp = scan.nextLine();
                            if (temp.length() > 0) {
                                String[] pass = temp.split(":");
                                finalGrade = valueOf(pass[1]);
                            }
                        }
                        scan.close();
                        break;
		            case "Attendance"://reads off the attendance file in the student folder
                        Path = String.format("src"+ File.separator + "BrownElementarySchool"+ File.separator + "Students"+ File.separator + "%s"+ File.separator + "Attendance.txt", student);
                        Path = System.getProperty("user.dir") + File.separator + Path;
                        scan = new Scanner(new File(Path));
                        while (scan.hasNextLine()) {
                            temp = scan.nextLine();
                            if (temp.length() > 0) {
                                String[] pass = temp.split(":");
                                attendanceGrade.add(valueOf(pass[1]));
                            }
                        }
                        scan.close();
                        break;
		            default:
		                System.out.println("Unrecognized value");//this case shouldn't happen
		                break;
		        }
	    	} catch (FileNotFoundException e) {//fileNotFoundException handling
                System.out.println("File not found for: " + value);
            }
	    }
    }
    
    /**
     * Calculates the average quiz grade by adding each grade from the ArrayList and dividing by total
     * @return returns the average quiz grade
     */
    public double getQuizAverage() {
        double total = 0;
        for (Object g: quizGrades) {
            double grade = (double) g;
            total += grade;
        }
        return total/quizGrades.size();
    }
    
    /**
     * Calculates the average Lab grade by adding each grade from the ArrayList and dividing by total
     * @return returns the average lab grade
     */
    public double getLabAverage() {
        double total = 0;
        for (Object g: labGrades) {
            double grade = (double) g;
            total += grade;
        }
        return total/labGrades.size();
    }

    /**
     * Calculates the average Project grade by adding each grade from the ArrayList and dividing by total
     * @return returns the average project grade
     */
    public double getProjectAverage() {
        double total = 0;
        for (Object g: projectGrade) {
            double grade = (double) g;
            total += grade;
        }
        return total/projectGrade.size();
    }

    /**
     * Calculates the average Test grade by adding each grade from the ArrayList and dividing by total
     * @return returns the average Test grade
     */
    public double getTestAverage() {
        double total = 0;
        for (Object g: testGrade) {
            double grade = (double) g;
            total += grade;
        }
        return total/testGrade.size();
    }

    /**
     * Calculates the average Attendance grade by adding each grade from the ArrayList and dividing by total
     * @return returns the average Attendance grade
     */
    public double getAttendanceAverage() {
        double total = 0;
        for (Object g: attendanceGrade) {
            double grade = (double) g;
            total += grade;
        }
        return total/attendanceGrade.size();
    }

    /**
     * returns the final exam grade
     * @return returns the final Grade
     */
    public double getFinalGrade(){
        return finalGrade;
    }
    
    /**
     * Adds up all of the grades and multiplies each value by the set predetermined weight for each section of the grade
     * @return returns the student's total grade for the class
     */
    public double getTotalGrade() {
        return ((getQuizAverage() * 0.2) + (getLabAverage() * 0.2) + (getProjectAverage() * 0.1) + (getTestAverage() * 0.2) + (finalGrade * 0.2) + (getAttendanceAverage() * 0.1));
    }
    
    /**
     * calculates the letter grade based on the students total grade
     * @return returns the letter grade correlating with the total
     */
    public String getLetterGrade() {
    	double totalGradeAverage = getTotalGrade();
        
        int range = (int)totalGradeAverage / 10; // This will help in categorizing the grade into a range
        String letter;

        switch (range) {
            case 10: // For grades 100
            case 9:  // For grades 90-99
                letter = "A";
                break;
            case 8:  // For grades 80-89
                letter = "B";
                break;
            case 7:  // For grades 70-79
                letter = "C";
                break;
            case 6:  // For grades 60-69
                letter = "D";
                break;
            default: // For grades below 60
                letter = "F";
                break;
        }

        return letter;
    }
    
    /**
     * Calculates the students GPA based upon the total grade
     * @return returns GPA
     */
    public double getGPA() {
        double totalGradeAverage = getTotalGrade();
        
        int range = (int)totalGradeAverage / 10; // This will help in categorizing the grade into a range
        double gpa;

        switch (range) {
            case 10: // For grades 100
            case 9:  // For grades 90-99
                gpa = 4.0;
                break;
            case 8:  // For grades 80-89
                gpa = 3.0;
                break;
            case 7:  // For grades 70-79
                gpa = 2.0;
                break;
            case 6:  // For grades 60-69
                gpa = 1.0;
                break;
            default: // For grades below 60
                gpa = 0.0;
                break;
        }

        return gpa;
    }
    
    /**
     * Overrides to string method to Displays all of the grades the student received
     */
    @Override
    public String toString() {
        return "\nQuiz Grades: " + quizGrades.toString() +
            "\nLab Grades: " + labGrades.toString() +
            "\nProject Grade: " + projectGrade +
            "\nTest Grade: " + testGrade +
            "\nFinal Grade: " + finalGrade +
            "\nAttendance Grade: " + attendanceGrade;
    }
}


