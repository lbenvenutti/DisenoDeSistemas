public class Main {
    public static void main(String[] args) {
        // Instanciamos el manager que acabamos de refactorizar
        TurnoManager manager = new TurnoManager();

        System.out.println("--- Cargando turnos ---");

        // 1. Paciente normal, OSDE (Premium)
        manager.procesar("Juan Perez", 30, "OSDE", false);

        // 2. Paciente urgente, SWISS (Premium)
        manager.procesar("Maria Gomez", 25, "SWISS", true);

        // 3. Paciente normal, PUBLICA
        manager.procesar("Carlos Lopez", 40, "PUBLICA", false);

        // 4. Prueba de validación: Nombre vacío (No debería agregarse)
        manager.procesar("", 50, "OSDE", false);

        // 5. Prueba de validación: Edad inválida (No debería agregarse)
        manager.procesar("Ana", 0, "SWISS", false);

        System.out.println("\n--- Mostrando la lista de turnos ---");
        // Mostramos los resultados para verificar que el formato es idéntico al original
        manager.mostrar();
    }
}