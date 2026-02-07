package encapsulation;

public class College {
	
		private int age;
		void setV(int age) {
			if(age>5 && age<25) {
				this.age = age;
			}
		}
		int getV() {
			return age;
		}
		public static void main(String[] args) {
			College m = new College();
			m.age =10;
			m.setV(10);
			
			System.out.println(m.getV());
		}

	}


