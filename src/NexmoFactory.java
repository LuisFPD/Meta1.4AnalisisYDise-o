//Proveedor 2 del servicio SMS
public class NexmoFactory implements NotificacionFactory {

    @Override
    public Notificador crearNotificador() {
        return new NexmoNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new NexmoConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new NexmoPlantilla();
    }
}

class NexmoConfigurador implements Configurador {
    private String apiKey;
    private String telefono;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.telefono = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Nexmo - API Key: " + apiKey + ", Telefono: " + telefono;
    }
}

class NexmoNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Nexmo] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado exitosamente via Nexmo");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Nexmo] Verificando conexión API...");
        return true;//Cambiar a False si queremos generar un error para probar proveedores alternativos
    }
}

class NexmoPlantilla implements Plantilla {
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

