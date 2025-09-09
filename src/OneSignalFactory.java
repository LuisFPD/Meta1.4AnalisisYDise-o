//Proveedor 2 del servicio PUSH
public class OneSignalFactory implements NotificacionFactory {

    @Override
    public Notificador crearNotificador() {
        return new OneSignalNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new OneSignalConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new OneSignalPlantilla();
    }
}

class OneSignalNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Enviando Push a: " + destinatario);
        System.out.println("Push: " + mensaje);
        System.out.println("Push enviado exitosamente via OneSignal");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexión API...");
        return true; //Cambiar a False si queremos generar un error para probar proveedores alternativos
    }
}

class OneSignalConfigurador implements Configurador {
    private String apiKey;
    private String push;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.push = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "OneSignal - API Key: " + apiKey + ", Push: " + push;
    }
}


class OneSignalPlantilla implements Plantilla {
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
