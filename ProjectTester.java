/**
 * This is the tester class to test out the functionality of the backend component of this program.
 */
public class ProjectTester {
	/**
	 * This method tests the GradeCalculator class
	 * @param args No args should be passed
	 */
	public static void main(String[] args) {
		String student = "Cyrus";
		
		GradeCalculator g1 = new GradeCalculator(student);
		g1.readGrades();
		System.out.println(g1.toString());
		System.out.println("Total Grade: " + g1.getTotalGrade());
		System.out.println("GPA: " + g1.getGPA());
		System.out.println("Letter Grade: " + g1.getLetterGrade());
	}
}
