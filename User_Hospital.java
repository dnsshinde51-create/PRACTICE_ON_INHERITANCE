package extend;

public class User_Hospital {
	
	public static void main(String[] args) {
		
		
		System.err.println("HOSPITAL DETAILS");
		
		Hospital hos = new Hospital();
		
		hos.hospitalname();
		hos.hospitalstaff();
		hos.totalbeds();
		
		System.err.println("NURSE DETAILS");
		
		Hospital_nurse nur = new Hospital_nurse();
		
		nur.Nursename();
		nur.Nurseid();
		
		System.err.println("DOCTOR DETAILS");
		
		Hospital_Doctor doc = new Hospital_Doctor();
		
		doc.Doctorname();
		doc.DoctorId();
		
		System.err.println("PATIENTS DETAILS");
		
		Hospital_Pateints pat = new Hospital_Pateints();
		
		pat.PatientsName();
		pat.Patientsid();
	}

}
