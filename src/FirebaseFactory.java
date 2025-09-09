//Proveedor 1 del servicio PUSH
public class FirebaseFactory implements NotificacionFactory {

    @Override
    public Notificador crearNotificador() {
        return new FirebaseNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new FirebaseConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new FirebasePlantilla();
    }
}

class FirebaseConfigurador implements Configurador {
    private String apiKey;
    private String push;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.push = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Firebase - API Key: " + apiKey + ", Push: " + push;
    }
}

class FirebaseNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Firebase] Enviando Push a: " + destinatario);
        System.out.println("Push: " + mensaje);
        System.out.println("Push enviado exitosamente via Firebase");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Firebase] Verificando conexión API...");
        return true;//Cambiar a False si queremos generar un error para probar proveedores alternativos
    }
}

class FirebasePlantilla implements Plantilla {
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
