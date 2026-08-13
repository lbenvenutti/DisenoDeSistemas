public class Turno {
    private String nombrePaciente;
    private int edad;
    private String obraSocial;
    private boolean urgente;

    public Turno(String nombrePaciente, int edad, String obraSocial, boolean urgente) {
        this.nombrePaciente = nombrePaciente;
        this.edad = edad;
        this.obraSocial = obraSocial;
        this.urgente = urgente;
    }

    @Override
    public String toString() {
        String turnoStr = nombrePaciente + "-" + edad + "-" + obraSocial;
        if (urgente) {
            turnoStr += "-URGENTE";
        }
        return turnoStr;
    }
}