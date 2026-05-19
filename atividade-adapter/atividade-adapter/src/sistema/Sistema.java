package sistema;

import adapter.*;

public class Sistema {

    private BancoAdapter banco;

    public Sistema(PerfilUsuario perfil) {

        switch (perfil) {

            case GRATUITO:
                banco = new ParadoxAdapter();
                break;

            case BASICO:
                banco = new FirebirdAdapter();
                break;

            case ULTIMATE:
                banco = new MySQLAdapter();
                break;
        }
    }

    public void iniciarSistema() {

        banco.conectar();
        banco.executarConsulta("SELECT * FROM usuarios");
    }
}
