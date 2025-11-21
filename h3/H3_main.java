package h3;

public class H3_main {
	
	public static void main (String [] args) {
			int [][] einheiten = new int [2] [15];
			einheiten [0] = new int [] {50000, 20000, 10000, 5000, 2000, 1000,500, 200, 100, 50, 20, 10, 5, 2, 1};
		    einheiten [1] = new int [] {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
		    int input = 12345;
		    int temp = input;
		    
		    for (int i = 0; i < 15; i++) {
		    	if (temp >= einheiten [1][i]) {
		    		int anzahl = temp / einheiten [0][i];
		    		einheiten [1][i] = anzahl;
		    		temp = temp % einheiten [0] [i];
		    	}
		    	
		    	if (temp == 0) {
		    		break;
		    	}
		    	
		   
		    }
		    
		    for (int i = 0; i < 15; i ++) {
				   System.out.println( "Betrag: " + einheiten[0][i]);
				   System.out.println("Anzahl: " + einheiten[1][i]);

		    }
		    
	}

	} 



