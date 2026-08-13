import java.util.ArrayList;
import java.util.List;

public class TurnoManager {

    private List<Turno> turnos = new ArrayList<>();
    private PacienteValidator validador = new PacienteValidator();

    public void procesar(String nombrePaciente, int edad, String obraSocialStr, boolean urgente) {

        if (validador.esValido(nombrePaciente, edad)) {

            try {
                ObraSocial obraSocialEnum = ObraSocial.valueOf(obraSocialStr);
                obraSocialEnum.imprimirMensaje();
            } catch (IllegalArgumentException e) {
                // Si la obra social no existe en el enum, continúa sin imprimir nada
            }

            Turno turno = new Turno(nombrePaciente, edad, obraSocialStr, urgente);

            turnos.add(turno);
            System.out.println("Turno agregado");
        }
    }

    public void mostrar() {
        for (Turno turno : turnos) {
            System.out.println(turno.toString());
        }
    }
}