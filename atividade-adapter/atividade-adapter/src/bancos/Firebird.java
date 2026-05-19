package bancos;

public class Firebird {

    public void iniciarFirebird() {
        System.out.println("Conectado ao banco Firebird.");
    }

    public void rodarSQL(String sql) {
        System.out.println("Executando no Firebird: " + sql);
    }
}
