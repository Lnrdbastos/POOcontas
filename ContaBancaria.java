package exercicio.excecao.contas;

public class ContaBancaria {

	private double saldo; 
	private double limite; 

	public ContaBancaria(double valorSaldo, double valorLimite) {
		this.saldo = valorSaldo;
		this.limite = valorLimite;
	}

	public double getSaldo() {
		return this.saldo;
	}

	protected double getLimite() {
		return this.limite;
	}

	public double getSaldoComLimite() {
		return this.saldo + this.limite;
	}

	public boolean sacar(double valor) throws ContaException {
		
		if (valor > 500.00) {
			throw new ContaException("Erro: Saque não pode ser superior a R$ 500,00 por operação.");
		}

		if (valor > this.getSaldoComLimite()) {
			throw new ContaException("Erro: Saldo insuficiente. Saldo disponível (Saldo + Limite): R$ " + getSaldoComLimite());
		}
        
        if (valor <= 0) {
            throw new ContaException("Erro: Valor do saque deve ser positivo.");
        }
        
		this.saldo -= valor;
		return true;
	}

	public void depositar(double valor) throws ContaException {
		
		if (valor > 1000.00) {
			throw new ContaException("Erro: Depósito não pode ser superior a R$ 1.000,00 por operação.");
		}
        
        if (valor <= 0) {
            throw new ContaException("Erro: Valor do depósito deve ser positivo.");
        }

		this.saldo += valor;
	}
}

