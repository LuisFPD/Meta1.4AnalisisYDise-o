//Proveedor 1 del servicio SMS
public class TwilioFactory implements NotificacionFactory {

    @Override
    public Notificador crearNotificador() {
        return new TwilioNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new TwilioConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new TwilioPlantilla();
    }
}

class TwilioConfigurador implements Configurador {
    private String apiKey;
    private String telefono;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.telefono = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Twilio - API Key: " + apiKey + ", Telefono: " + telefono;
    }
}

class TwilioNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Twilio] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado exitosamente via Twilio");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Twilio] Verificando conexión API...");
        return true;//Cambiar a False si queremos generar un error para probar proveedores alternativos
    }
}

class TwilioPlantilla implements Plantilla {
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