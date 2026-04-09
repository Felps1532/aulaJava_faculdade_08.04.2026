public class Conta {
    // Atributos da classe
    private double saldo;
    // apagado o nome da conta
    private static int numero;
    private double limite;
    private Cliente cliente;

    public Conta() {
        numero++;
    }

    public Conta(double saldo, double limite, Cliente cliente) {
        this.saldo = saldo;
        this.limite = limite;
        this.cliente = cliente;
        numero++;
    }

    // getters e setters
    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setNumero(int numero) {
        numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    private double getSaldo() {
        return this.saldo;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public double getLimite() {
        return this.limite;
    }

    public void saque(double valor) {
        if (saldo >= valor && valor > 0) {
            // this.saldo = this.saldo - valor;
            this.setSaldo(this.saldo -= valor);
            System.out.println("Saque efetuado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido");
        }
        System.out.println("Seu saldo atual é: " + this.saldo);
    }

    boolean sacarVerfica(double quantidade) {
        if (quantidade > saldo && quantidade <= 0) {
            return false;
        } else {
            this.saldo -= quantidade;
            return true;
        }
    }

    // método padrão para visualizar o objeto
    public String toString() {
        return " | Num.: " + numero
                + " | Saldo: " + this.saldo
                + " | Limite: " + this.limite
                + " | Cliente: " + this.cliente.toString();
    }

}
