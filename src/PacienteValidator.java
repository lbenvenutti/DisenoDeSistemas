public class PacienteValidator {
    public boolean esValido(String nombrePaciente, int edad) {
        return nombrePaciente != null && !nombrePaciente.isEmpty() && edad > 0;
    }
}