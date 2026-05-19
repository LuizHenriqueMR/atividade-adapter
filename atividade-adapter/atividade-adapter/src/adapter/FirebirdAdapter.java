package adapter;

import bancos.Firebird;

public class FirebirdAdapter implements BancoAdapter {

    private Firebird firebird;

    public FirebirdAdapter() {
        firebird = new Firebird();
    }

    @Override
    public void conectar() {
        firebird.iniciarFirebird();
    }

    @Override
    public void executarConsulta(String sql) {
        firebird.rodarSQL(sql);
    }
}
