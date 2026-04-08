public class Loja {
    public static void main(String[] args) throws Exception {
        Produto[] principais = new Produto[3];

        Livro harryPote = new Livro("Harry Pote", 12, "12345", "Daniel Henrique");
        CD robertoCarlos = new CD("Esse cara sou eu", 20, "12334", 1);
        DVD eraDoGelo = new DVD("Já Era o Gelo", 33, "1234", 2);

        principais[0] = harryPote;
        principais[1] = robertoCarlos;
        principais[2] = eraDoGelo;

        for (int i = 0; i < principais.length; i++) {
            System.out.println(principais[i].toString());
            System.out.println("\n------------------------");
        }
    }
}
