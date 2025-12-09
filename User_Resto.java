package extend;

public class User_Resto {
	
	public static void main(String[] args) {
		
		System.err.println("RESTAURANT INFORMATION....!");
		
		Resto res = new Resto();
		
		res.Restoname();
		res.Restocity();
		res.RestoLiceNo();
		
		System.err.println("MENU INFORMATION....!");
		
		Resto_Menu men = new Resto_Menu();
		
		men.Menu1();
		men.Menu2();
		men.Menu3();
		men.Menu4();
		
		System.err.println("CHEF INFORMATION...!");
		
		Resto_Chef chef = new Resto_Chef();
		
		chef.chef1();
		chef.chef2();
		chef.chef3();
		
		System.err.println("TABLE INFORMATION...!");
		
		Resto_Table tab = new Resto_Table();
		
		tab.Table1();
		tab.Table2();
		tab.Table3();
		
	}

}
