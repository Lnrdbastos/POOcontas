package exercicio.excecao.contas;

public class TesteConta {

    public static void main(String[] args) {
        
        ContaBancaria conta = new ContaBancaria(100.00, 300.00);
        System.out.println("Conta criada com Saldo: R$ " + conta.getSaldo() + ", Limite: R$ " + conta.getLimite());
        System.out.println("Saldo disponível total: R$ " + conta.getSaldoComLimite());
        System.out.println("-------------------------------------------------");

        try {
            System.out.println("Tentando depositar R$ 200.00...");
            conta.depositar(200.00);
            System.out.println("Depósito OK. Saldo atual: R$ " + conta.getSaldo()); 
        } catch (ContaException e) {
            System.out.println("Falha no depósito: " + e.getMessage());
        }
        
        try {
            System.out.println("\nTentando depositar R$ 1500.00...");
            conta.depositar(1500.00);
            System.out.println("Depósito OK. Saldo atual: R$ " + conta.getSaldo());
        } catch (ContaException e) {
            System.out.println("Falha esperada no depósito: " + e.getMessage());
        }
        System.out.println("Saldo após tentativa: R$ " + conta.getSaldo()); 
        System.out.println("-------------------------------------------------");

        try {
            System.out.println("\nTentando sacar R$ 100.00...");
            conta.sacar(100.00);
            System.out.println("Saque OK. Saldo atual: R$ " + conta.getSaldo()); 
            } catch (ContaException e) {
            System.out.println("Falha no saque: " + e.getMessage());
        }

        try {
            System.out.println("\nTentando sacar R$ 600.00...");
            conta.sacar(600.00);
            System.out.println("Saque OK. Saldo atual: R$ " + conta.getSaldo());
        } catch (ContaException e) {
            System.out.println("Falha esperada no saque: " + e.getMessage());
        }
        System.out.println("Saldo após tentativa: R$ " + conta.getSaldo()); 

     
        try {
            System.out.println("\nTentando sacar R$ 350.00 (usando o limite)...");
            conta.sacar(350.00);
            System.out.println("Saque OK. Saldo atual: R$ " + conta.getSaldo()); 
        } catch (ContaException e) {
            System.out.println("Falha no saque: " + e.getMessage());
        }

        try {
            System.out.println("\nTentando sacar R$ 200.00 (saldo insuficiente)...");
            conta.sacar(200.00);
            System.out.println("Saque OK. Saldo atual: R$ " + conta.getSaldo());
        } catch (ContaException e) {
            System.out.println("Falha esperada no saque: " + e.getMessage());
        }
        System.out.println("Saldo final: R$ " + conta.getSaldo());
        System.out.println("-------------------------------------------------");

    }
}