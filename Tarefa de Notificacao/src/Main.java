public class Main {

    public static void main(String[] args){

        new UsuarioService(new EmailNotificador()).registrar("Vinicius");
        System.out.println();
        new UsuarioService(new SmsNotificador()).registrar("Juliana");
        System.out.println();
        new UsuarioService(new WhatsappNotificador()).registrar("Tania");


    }
}
