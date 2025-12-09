package extend;

public class User_Family {
	
	public static void main(String[] args) {
		
		Family fam = new Family();
		
		fam.Members();
		
		Family_Father  father = new Family_Father();
		
		father.Fathername();
		father.Fatherage();
		father.Fatherweight();
		
		Family_Mother mom = new Family_Mother();
		
		mom.Mothername();
		mom.Motherage();
		mom.Motherweight();
		
		Family_Son son = new Family_Son();
		
		son.Sonname();
		son.Sonage();
		son.Sonweight();
	}

}
