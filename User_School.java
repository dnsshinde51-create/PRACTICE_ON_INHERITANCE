package extend;

public class User_School {
	
	public static void main(String[] args) {
		
		System.err.println("SCHOOL DETAILS....!");
		
		School sch = new School();
		
		sch.Schoolname();
		sch.Schoolcity();
		sch.Schoolno();
		
		System.err.println("STUDENTS DETAILS....!");
		
		School_students stud = new School_students();
		
		stud.studname();
		stud.Studcity();
		stud.Studrollno();
		
		System.err.println("TEACHER DETAILS....!");
		
		School_teacher tea = new School_teacher();
		
		tea.Teachername();
		tea.Teacherid();
		tea.Teachercity();
	}

}
