package hasarelation2;

public class Computer {
	public static void main(String[] args) {
		computerr c = new computerr();
		c.getRAM().setSizee(70);
		c.getCPU().setSize(80);
		c.display();
		
	}

}
class CPU{
	int size;

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
	
}
class RAM{
	int sizee;

	public int getSizee() {
		return sizee;
	}

	public void setSizee(int sizee) {
		this.sizee = sizee;
	}
	
}
class computerr{
	RAM r = new RAM();
	CPU cp = new CPU();
	public CPU getCPU(){
		return cp;
	}
	public RAM getRAM() {
		return r;
	}
	void display() {
		System.out.println("RAM Size: " + r.sizee);
		System.out.println("CPU Size: " + cp.size);
	}
	
}
