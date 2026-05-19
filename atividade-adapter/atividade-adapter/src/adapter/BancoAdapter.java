package adapter;

public interface BancoAdapter {

    void conectar();

    void executarConsulta(String sql);
}
