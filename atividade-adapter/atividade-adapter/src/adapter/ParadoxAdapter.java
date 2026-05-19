package adapter;

import bancos.Paradox;

public class ParadoxAdapter implements BancoAdapter {

    private Paradox paradox;

    public ParadoxAdapter() {
        paradox = new Paradox();
    }

    @Override
    public void conectar() {
        paradox.abrirParadox();
    }

    @Override
    public void executarConsulta(String sql) {
        paradox.executarParadox(sql);
    }
}
