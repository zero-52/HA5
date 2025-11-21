package h2;

public class H2_main {
	public static void main (String[] args) {
		int n = 28512345;
		int digits = 0;
		int [] a = new int [9];
		
		if (n == 0) {
			digits = 1;
			a [8] = 0;
		}
		else {
			int temp = n;
			int index = 8;
			while (temp > 0 && index >= 0) {
				a [index] = temp % 10;
				temp = temp / 10;
				digits++;
				index--;
			}
		}
		System.out.println("Anzahl der Ziffern = " + digits);
		System.out.println("Das Array lautet:");
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
	
		
	}

}
