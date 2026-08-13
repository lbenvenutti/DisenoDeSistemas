public enum ObraSocial {
    OSDE("Paciente premium"),
    SWISS("Paciente premium"),
    PUBLICA("Paciente publico");

    private final String mensaje;

    ObraSocial(String mensaje) {
        this.mensaje = mensaje;
    }

    public void imprimirMensaje() {
        System.out.println(this.mensaje);
    }
}