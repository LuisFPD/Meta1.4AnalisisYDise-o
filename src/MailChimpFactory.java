//Proveedor 2 del servicio Email
public class MailChimpFactory implements NotificacionFactory {

    @Override
    public Notificador crearNotificador() {
        return new MailChimpNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new MailChimpConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new MailChimpPlantilla();
    }
}
class MailChimpConfigurador implements Configurador {
    private String apiKey;
    private String dominio;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.dominio = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "SendGrid - API Key: " + apiKey + ", Dominio: " + dominio;
    }
}

class MailChimpNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[MailChimp] Enviando email a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Email enviado exitosamente via MailChimp");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[MailChimp] Verificando conexión API...");
        return true;//Cambiar a False si queremos generar un error para probar proveedores alternativos
    }
}

class MailChimpPlantilla implements Plantilla {
    private String estilo = "normal";
    @Override
    public String aplicarPlantilla(String mensaje) {
        String encabezado;

        switch (estilo.toLowerCase()) {
            case "urgente":
                encabezado = "[URGENTE] ";
                break;
            default:
                encabezado = "";
        }
        return encabezado + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}


