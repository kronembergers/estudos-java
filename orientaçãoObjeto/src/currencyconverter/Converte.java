package currencyconverter;

public class Converte {
	
	 public static final double IOF = 6.0;

	    public static double dollarToReal(double dollarPrice, double amount) {
	    	return amount * dollarPrice *(1.0 + IOF / 100.0);
		
		
		
	}
}
