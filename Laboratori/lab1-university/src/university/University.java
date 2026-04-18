package university;
import java.util.logging.Logger;

/**
 * This class represents a university education system.
 * 
 * It manages students and courses.
*
*/
public class University {
	// le costatni possono esser pubbliche perché tanto non possono esser modificate
	public final static int MAX_ISCRITTI = 100;
	public final static int MIN_STUD_ID = 10000;
	public final static int MIN_COD_CORSO = 10;
	public final static int MAX_CORSI = 50;
	
	private String nomeUniversità;
	private String rettore;
	private int idStudente=MIN_STUD_ID;
	private int codCorso=MIN_COD_CORSO;

	// Studenti iscritti all'università
	private Studente studIscritti [] = new Studente[MAX_ISCRITTI];
	// Corsi propri dell'università
	private Corso corsi [] = new Corso[MAX_CORSI];

// R1
	/**
	 * Constructor
	 * @param name name of the university
	 */
	public University(String name){
		// Example of logging
		// logger.info("Creating extended university object");
		nomeUniversità = name;
	}
	
	/**
	 * Getter for the name of the university
	 * 
	 * @return name of university
	 */
	public String getName(){
		return nomeUniversità;
	}
	
	/**
	 * Defines the rector for the university
	 * 
	 * @param first first name of the rector
	 * @param last	last name of the rector
	 */
	public void setRector(String first, String last){
		rettore = first + " " + last;
	}
	
	/**
	 * Retrieves the rector of the university with the format "First Last"
	 * 
	 * @return name of the rector
	 */
	public String getRector(){
		return rettore;
	}
	
// R2
	/**
	 * Enrol a student in the university
	 * The university assigns ID numbers 
	 * progressively from number 10000.
	 * 
	 * @param first first name of the student
	 * @param last last name of the student
	 * 
	 * @return unique ID of the newly enrolled student
	 */
	public int enroll(String first, String last){
		studIscritti[idStudente-MIN_STUD_ID] = new Studente(first + " " + last, idStudente);
		logger.info("New student enrolled: " + idStudente + " , " + first + last);
		return idStudente++;
	}
	
	/**
	 * Retrieves the information for a given student.
	 * The university assigns IDs progressively starting from 10000
	 * 
	 * @param id the ID of the student
	 * 
	 * @return information about the student
	 */
	public String student(int id){
		studIscritti[id-MIN_STUD_ID].getNome();
		return id + " " + studIscritti[id-MIN_STUD_ID].getNome();
	}
	
// R3
	/**
	 * Activates a new course with the given teacher
	 * Course codes are assigned progressively starting from 10.
	 * 
	 * @param title title of the course
	 * @param teacher name of the teacher
	 * 
	 * @return the unique code assigned to the course
	 */
	public int activate(String title, String teacher){
		corsi[codCorso-MIN_COD_CORSO] = new Corso(title, teacher, codCorso);
		logger.info("New course activated: " + codCorso + title);
		return codCorso++;
	}


	/**
	 * Retrieve the information for a given course.
	 * 
	 * The course information is formatted as a string containing 
	 * code, title, and teacher separated by commas, 
	 * e.g., {@code "10,Object Oriented Programming,James Gosling"}.
	 * 
	 * @param code unique code of the course
	 * 
	 * @return information about the course
	 */
	public String course(int code){
		return code + "," + corsi[code-MIN_COD_CORSO].getTitolo() + "," + corsi[code-MIN_COD_CORSO].getNomeResp();
	}
	
// R4
	/**
	 * Register a student to attend a course
	 * @param studentID id of the student
	 * @param courseCode id of the course
	 */
	public void register(int studentID, int courseCode){
		corsi[courseCode - MIN_COD_CORSO].iscrizione(studIscritti[studentID-MIN_STUD_ID]);
		logger.info("Student " + studentID + " signed up for course " + courseCode);
	}
	
	/**
	 * Retrieve a list of attendees.
	 * 
	 * The students appear one per row (rows end with `'\n'`) 
	 * and each row is formatted as describe in in method {@link #student}
	 * 
	 * @param courseCode unique id of the course
	 * @return list of attendees separated by "\n"
	 */
	public String listAttendees(int courseCode){
		StringBuilder studentiCorso = new StringBuilder();
		for (Studente s : corsi[courseCode-MIN_COD_CORSO].getIscritti()) {
			if (s!=null)
				studentiCorso.append(s.getMatricola() + " " + s.getNome() + "\n");
			else break;
		}
		return studentiCorso.toString();
	}

	/**
	 * Retrieves the study plan for a student.
	 * 
	 * The study plan is reported as a string having
	 * one course per line (i.e. separated by '\n').
	 * The courses are formatted as describe in method {@link #course}
	 * 
	 * @param studentID id of the student
	 * 
	 * @return the list of courses the student is registered for
	 */
	public String studyPlan(int studentID){
		StringBuilder elenco = new StringBuilder();
		for (Corso c : corsi) {	
			if(c!=null){
				for (Studente s : c.getIscritti()) {
					if(s!= null){
						if(studentID == s.getMatricola()) {
							elenco.append(c.getCodCorso() + ","+c.getTitolo()+","+s.getNome()+"\n");
						}
					} else{break;}
				}
			}
		}
		return elenco.toString();
	}

// R5
	/**
	 * records the grade (integer 0-30) for an exam can 
	 * 
	 * @param studentId the ID of the student
	 * @param courseID	course code 
	 * @param grade		grade ( 0-30)
	 */
	public void exam(int studentId, int courseID, int grade) {
		Corso c = corsi[courseID-MIN_COD_CORSO];
		Studente iscrizioni[] = c.getIscritti();
		int i=0;
        while(iscrizioni[i].getMatricola() != studentId && i<iscrizioni.length && iscrizioni[i]!=null){
            i++;
        }
		iscrizioni[i].faEsame(courseID, grade);
		logger.info("Student " + studentId + " took an exam in course " + courseID + " with grade " + grade);
	}

	/**
	 * Computes the average grade for a student and formats it as a string
	 * using the following format 
	 * 
	 * {@code "Student STUDENT_ID : AVG_GRADE"}. 
	 * 
	 * If the student has no exam recorded the method
	 * returns {@code "Student STUDENT_ID hasn't taken any exams"}.
	 * 
	 * @param studentId the ID of the student
	 * @return the average grade formatted as a string.
	 */
	public String studentAvg(int studentId) {
		float studAvg = studIscritti[studentId-MIN_STUD_ID].getStudAvg();
		if(studAvg==0){
			return "Student " + studentId + " hasn't taken any exams";
		}
		return "Student " + studentId + " : " + studAvg;
	}
	
	/**
	 * Computes the average grades of all students that took the exam for a given course.
	 * 
	 * The format is the following: 
	 * {@code "The average for the course COURSE_TITLE is: COURSE_AVG"}.
	 * 
	 * If no student took the exam for that course it returns {@code "No student has taken the exam in COURSE_TITLE"}.
	 * 
	 * @param courseId	course code 
	 * @return the course average formatted as a string
	 */
	public String courseAvg(int courseId) {
		float somma=0;
		int cnt=0;
		Corso c = corsi[courseId-MIN_COD_CORSO];
		Studente st[] = c.getIscritti();
		for (Studente s : st) {
			if(s != null){
				for (Esame es : s.getEsami()) {
					if(es != null){
						if(es.getCodCorso() == courseId){
							somma+=es.getVoto();
							cnt++;
						}
					}
				}
			}
		}
		if(cnt==0) return "No student has taken the exam in " + c.getTitolo();
		return "The average for the course " + c.getTitolo() + " is: " + somma/cnt;
	}
	

// R6
	/**
	 * Retrieve information for the best students to award a price.
	 * 
	 * The students' score is evaluated as the average grade of the exams they've taken. 
	 * To take into account the number of exams taken and not only the grades, 
	 * a special bonus is assigned on top of the average grade: 
	 * the number of taken exams divided by the number of courses the student is enrolled to, multiplied by 10.
	 * The bonus is added to the exam average to compute the student score.
	 * 
	 * The method returns a string with the information about the three students with the highest score. 
	 * The students appear one per row (rows are terminated by a new-line character {@code '\n'}) 
	 * and each one of them is formatted as: {@code "STUDENT_FIRSTNAME STUDENT_LASTNAME : SCORE"}.
	 * 
	 * @return info on the best three students.
	 */
	public String topThreeStudents() {
		float punti=0;
		float b1=0, b2=0, b3=0;
		Studente s1=null, s2=null, s3=null;
		StringBuilder stringa = new StringBuilder();
		
		for (Studente s : studIscritti) {
			if(s!= null){
				punti = s.getStudAvg();
				punti+= (s.getNumTry() / s.getNumIsc(corsi))*10;
				if(punti>b3){
					if(punti>b2){
						if(punti>b1){
							b3=b2;
							b2=b1;
							b1=punti;
							s3=s2;
							s2=s1;
							s1=s;
						}else{
							b3=b2;
							b2=punti;
							s3=s2;
							s2=s;
						}
					}else{
						s3=s;
						b3=punti;
					}
				}
			}
		}
		if(s1!=null)stringa.append(s1.getNome() + " : " + b1 + "\n");
		if(s2!=null)stringa.append(s2.getNome() + " : " + b2 + "\n" ); 
		if(s3!=null)stringa.append(s3.getNome() + " : " + b3 + "\n"); 
		return stringa.toString();
	}

// R7
    /**
     * This field points to the logger for the class that can be used
     * throughout the methods to log the activities.
     */
    public static final Logger logger = Logger.getLogger("University");

}
