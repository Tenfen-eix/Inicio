package fag.objetos;

public class Conta {
	private String titular;
	private double saldo;

	public Conta() {

	}

	public Conta(String titular, double saldo) {
		setTitular(titular);
		setSaldo(saldo);
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		if (titular != null && !titular.isBlank()) {
			this.titular = titular;
		}
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		if (saldo != 0) {
			this.saldo = saldo;
		}

	}

}
