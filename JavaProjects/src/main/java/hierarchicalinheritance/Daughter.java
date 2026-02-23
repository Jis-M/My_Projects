package hierarchicalinheritance;

public class Daughter extends Father{
	public void demo() {
		System.out.println("Inside daughter class");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Daughter obj = new Daughter();
		obj.demo();
		obj.show();

	}

}
