import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Cliente cliente1 = new Cliente("Felipe", "Belomi", "121121212-12");
        Conta conta1 = new Conta(12000, 300000, cliente1);
        Conta contaVazia = new Conta();

        System.out.println(conta1.toString());

        sc.close();// fechar o scanner
    }
}