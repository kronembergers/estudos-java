package entidedies;

public class entideides {
	private int conta;
	private  String nome;
    private double saldo;
    
    
	


 public entideides(int conta , String nome) {
		
		this.conta = conta;
		this.nome = nome;
	}



    public entideides(int conta, String nome, double depositoInicial) {
   	   this.conta = conta;
   		this.nome = nome;
   		deposito(depositoInicial);
	}

 public void  saque (double valor) {
		this.saldo -= (valor + 5.0);
	}

public void deposito(double valor) {
	saldo += valor;
	
}



 public  double getSaldo() {
	return saldo;
 }

 public String toString() {
	    return "Account " + conta + ", Holder: " + nome
	         + ", Balance: $ " + String.format("%.2f", saldo);
 } 
 
 
 } 


