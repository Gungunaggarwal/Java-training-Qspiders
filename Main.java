package hasarelation2;

public class Main {
	public static void main(String[] args) {
		School s = new School();
		System.out.println(s.getC().depart);
	}

}
class Principal{
	String depart;
	Principal(String depart){
		this.depart = depart;
		
	}
	public String getDepart() {
		return depart;
	}
	public void setDepart(String depart) {
		this.depart = depart;
	}
}
class School{
	Principal p = new Principal("Xyz");
	public Principal getC() {
		return p;
	}
}
