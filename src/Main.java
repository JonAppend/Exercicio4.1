public class Main {

    public static void main(String[] args) {

        System.out.println(">>> Criando contas bancárias...");
        ContaBancaria conta1 = new ContaBancaria("12345-6", "Carlos Pereira", 1000.00);
        ContaBancaria conta2 = new ContaBancaria("98765-4", "Fernanda Costa", 500.50);

        System.out.println("Saldos iniciais:");
        conta1.consultarSaldo();
        conta2.consultarSaldo();

        System.out.println(" Realizando operações na Conta 1...");
        conta1.depositar(250.00);
        conta1.sacar(150.00);
        conta1.sacar(1200.00);

        System.out.println("Realizando operações na Conta 2...");
        conta2.sacar(100.00);
        conta2.depositar(300.00);
        conta2.sacar(800.00);

        System.out.println("Saldos finais:");
        conta1.consultarSaldo();
        conta2.consultarSaldo();
    }
}