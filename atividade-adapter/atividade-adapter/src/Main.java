import sistema.PerfilUsuario;
import sistema.Sistema;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== CLIENTE GRATUITO ===");
        Sistema sistema1 = new Sistema(PerfilUsuario.GRATUITO);
        sistema1.iniciarSistema();

        System.out.println("\n=== CLIENTE BÁSICO ===");
        Sistema sistema2 = new Sistema(PerfilUsuario.BASICO);
        sistema2.iniciarSistema();

        System.out.println("\n=== CLIENTE ULTIMATE ===");
        Sistema sistema3 = new Sistema(PerfilUsuario.ULTIMATE);
        sistema3.iniciarSistema();
    }
}
