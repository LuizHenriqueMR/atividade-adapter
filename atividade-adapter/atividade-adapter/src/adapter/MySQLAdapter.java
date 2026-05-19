package adapter;

import bancos.MySQL;

public class MySQLAdapter implements BancoAdapter {

    private MySQL mysql;

    public MySQLAdapter() {
        mysql = new MySQL();
    }

    @Override
    public void conectar() {
        mysql.conectarMySQL();
    }

    @Override
    public void executarConsulta(String sql) {
        mysql.executarMySQL(sql);
    }
}
