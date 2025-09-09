// Cliente principal + funcionalidad para un cliente alternativo ene dado caso de que el principal falle.
public class SistemaNotificaciones {
    private NotificacionFactory factory;
    private Notificador notificador;
    private Configurador configurador;
    private Plantilla plantilla;

    private NotificacionFactory factoryAlternativa;

    public SistemaNotificaciones(NotificacionFactory factory) {
        this.factory = factory;
    }

    public void setFactoryAlternativa(NotificacionFactory factoryAlternativa) {
        this.factoryAlternativa = factoryAlternativa;
    }

    public void inicializar() {
        this.notificador = factory.crearNotificador();
        this.configurador = factory.crearConfigurador();
        this.plantilla = factory.crearPlantilla();
    }

    public void configurarSistema(String[] parametros) {
        configurador.configurar(parametros);
        System.out.println("Configuración: " + configurador.obtenerConfiguracion());
    }

    public void enviarNotificacion(String destinatario, String mensaje) {
        if (notificador.verificarConexion()) {
            String mensajeFormateado = plantilla.aplicarPlantilla(mensaje);
            notificador.enviar(destinatario, mensajeFormateado);
        } else {
            System.out.println("Error: No hay conexión con el proveedor principal");
            if (factoryAlternativa != null) {
                System.out.println("Probando proveedor alternativo");
                this.notificador = factoryAlternativa.crearNotificador();
                this.configurador = factoryAlternativa.crearConfigurador();
                this.plantilla = factoryAlternativa.crearPlantilla();

                if (notificador.verificarConexion()) {
                    String mensajeFormateado = plantilla.aplicarPlantilla(mensaje);
                    notificador.enviar(destinatario, mensajeFormateado);
                } else {
                    System.out.println("Error: el proveedor alternativo falló");
                }
            }
        }
    }

    public void probarPlantilla(String mensaje) {
        plantilla.setEstilo("urgente");
        String resultado = plantilla.aplicarPlantilla(mensaje);
        System.out.println("Plantilla aplicada: " + resultado);
    }
}
