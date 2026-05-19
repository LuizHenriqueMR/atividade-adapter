package bancos;

public class MySQL {

    public void conectarMySQL() {
        System.out.println("Conectado ao banco MySQL.");
    }

    public void executarMySQL(String query) {
        System.out.println("Executando no MySQL: " + query);
    }
}
