//Meta 1-4 Análisis y diseño de sistemas - Luis Fernando Prieto Duarte
public class Main {
    public static void main(String[] args) {
        // Prueba con Email sendgrid
        // Configuración desde sistema externo
        String plataforma1 = "email"; // email, sms, push
        String proveedor1 = "sendgrid"; // sendgrid-mailchimp, twilio-nexmo, firebase-onesignal

        NotificacionFactory factory1 = obtenerFactory(plataforma1, proveedor1);
        NotificacionFactory alternativo1 = obtenerFactory("email", "mailchimp");

        SistemaNotificaciones sistema1 = new SistemaNotificaciones(factory1);
        sistema1.setFactoryAlternativa(alternativo1);
        sistema1.inicializar();

        // Configurar con parámetros específicos
        String[] configEmail1 = {"SG-123456", "miempresa.com"};
        sistema1.configurarSistema(configEmail1);

        System.out.println("\n=== Probando Plantilla ===");
        sistema1.probarPlantilla("Su pedido ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema1.enviarNotificacion("cliente@email.com", "Su orden #1234 está lista");
        System.out.println("\n");

        // Prueba con Email mailchimp
        // Configuración desde sistema externo
        String plataforma2 = "email"; // email, sms, push
        String proveedor2 = "mailchimp"; // sendgrid-mailchimp, twilio-nexmo, firebase-onesignal

        NotificacionFactory factory2 = obtenerFactory(plataforma2, proveedor2);
        NotificacionFactory alternativo2 = obtenerFactory("email", "sendgrid");

        SistemaNotificaciones sistema2 = new SistemaNotificaciones(factory2);
        sistema2.setFactoryAlternativa(alternativo2);
        sistema2.inicializar();

        // Configurar con parámetros específicos
        String[] configEmail2 = {"SG-123456", "miempresa.com"};
        sistema2.configurarSistema(configEmail2);

        System.out.println("\n=== Probando Plantilla ===");
        sistema2.probarPlantilla("Su pedido ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema2.enviarNotificacion("cliente@email.com", "Su orden #1234 está lista");
        System.out.println("\n");

        // Prueba con sms twilio
        // Configuración desde sistema externo
        String plataforma3 = "sms"; // email, sms, push
        String proveedor3 = "twilio"; // sendgrid-mailchimp, twilio-nexmo, firebase-onesignal

        NotificacionFactory factory3 = obtenerFactory(plataforma3, proveedor3);
        NotificacionFactory alternativo3 = obtenerFactory("sms", "nexmo");

        SistemaNotificaciones sistema3 = new SistemaNotificaciones(factory3);
        sistema3.setFactoryAlternativa(alternativo3);
        sistema3.inicializar();

        // Configurar con parámetros específicos
        String[] configSMS1 = {"SG-123456", "6861111111"};
        sistema3.configurarSistema(configSMS1);

        System.out.println("\n=== Probando Plantilla ===");
        sistema3.probarPlantilla("Su mensaje ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema3.enviarNotificacion("6860000001", "Su mensaje a llegado");
        System.out.println("\n");

        // Prueba con sms twilio
        // Configuración desde sistema externo
        String plataforma4 = "sms"; // email, sms, push
        String proveedor4 = "nexmo"; // sendgrid-mailchimp, twilio-nexmo, firebase-onesignal

        NotificacionFactory factory4 = obtenerFactory(plataforma4, proveedor4);
        NotificacionFactory alternativo4 = obtenerFactory("sms", "twilio");

        SistemaNotificaciones sistema4 = new SistemaNotificaciones(factory4);
        sistema4.setFactoryAlternativa(alternativo4);
        sistema4.inicializar();

        // Configurar con parámetros específicos
        String[] configSMS2 = {"SG-123456", "6862222222"};
        sistema4.configurarSistema(configSMS2);

        System.out.println("\n=== Probando Plantilla ===");
        sistema4.probarPlantilla("Su mensaje ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema4.enviarNotificacion("6860000002", "Su mensaje a llegado");
        System.out.println("\n");

        // Prueba con push firebase
        // Configuración desde sistema externo
        String plataforma5= "push"; // email, sms, push
        String proveedor5 = "firebase"; // sendgrid-mailchimp, twilio-nexmo, firebase-onesignal

        NotificacionFactory factory5 = obtenerFactory(plataforma5, proveedor5);
        NotificacionFactory alternativo5 = obtenerFactory("push", "onesignal");

        SistemaNotificaciones sistema5 = new SistemaNotificaciones(factory5);
        sistema5.setFactoryAlternativa(alternativo5);
        sistema5.inicializar();

        // Configurar con parámetros específicos
        String[] configPUSH1 = {"SG-123456", "CelularEmpresa"};
        sistema5.configurarSistema(configPUSH1);

        System.out.println("\n=== Probando Plantilla ===");
        sistema5.probarPlantilla("Su push ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema5.enviarNotificacion("Celular", "Su push a llegado");
        System.out.println("\n");

        // Prueba con push onesignal
        // Configuración desde sistema externo
        String plataforma6 = "push"; // email, sms, push
        String proveedor6 = "onesignal"; // sendgrid-mailchimp, twilio-nexmo, firebase-onesignal

        NotificacionFactory factory6 = obtenerFactory(plataforma6, proveedor6);
        NotificacionFactory alternativo6 = obtenerFactory("push", "firebase");

        SistemaNotificaciones sistema6 = new SistemaNotificaciones(factory6);
        sistema6.setFactoryAlternativa(alternativo6);
        sistema6.inicializar();

        // Configurar con parámetros específicos
        String[] configPUSH2 = {"SG-123456", "CelularEmpresa"};
        sistema6.configurarSistema(configPUSH2);

        System.out.println("\n=== Probando Plantilla ===");
        sistema6.probarPlantilla("Su push ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema6.enviarNotificacion("Celular", "Su push a llegado");
        System.out.println("\n");
    }

    private static NotificacionFactory obtenerFactory(String plataforma, String proveedor) {
        switch (plataforma + "-" + proveedor) {
            case "email-sendgrid":
                return new SendGridFactory();
            case "email-mailchimp":
                return new MailChimpFactory();

            case "sms-twilio":
                return new TwilioFactory();

            case "sms-nexmo":
                return new NexmoFactory();

            case "push-firebase":
                return new FirebaseFactory();

            case "push-onesignal":
                return new OneSignalFactory();

            default:
                throw new IllegalArgumentException("Combinación no soportada");
        }
    }
}
