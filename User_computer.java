package extend;

public class User_computer {
	
	public static void main(String[] args) {
		
		System.err.println("COMPUTER DETAILS");
		System.out.println(" ");
		
		Computer com = new Computer();
		
		com.myComputer();
		com.myProcessor();
		com.myStorage();
		System.out.println(" ");
		
		Computer_CPU comp = new Computer_CPU();
		
		comp.myCPU();
		comp.mybrand();
		System.out.println(" ");
		
		Computer_keyboard key = new Computer_keyboard();
		
		key.mykeyboard();
		key.mybrand();
		System.out.println(" ");
		
		Computer_mouse mou = new Computer_mouse();
		
		mou.myMouse();
		mou.mybrand();
	}

}
