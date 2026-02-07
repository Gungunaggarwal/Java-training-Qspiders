package encapsulation;

public class Mobile {
	private int volume;
	void setV(int volume) {
		if(volume>0 && volume<100) {
			this.volume = volume;
		}
	}
	int getV() {
		return volume;
	}
	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.volume =10;
		m.setV(10);
		
		System.out.println(m.getV());
	}

}



