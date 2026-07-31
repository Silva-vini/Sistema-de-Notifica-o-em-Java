public class UsuarioService {


    private final Notificador notificador;


    public UsuarioService(Notificador notificador) {
        this.notificador = notificador;

    }

    public void registrar(String nome){
        System.out.println("Usuário " + nome + " registrado.");
        notificador.enviarMensagem("bem-vindo(a) " + nome + "!");
    }
}
