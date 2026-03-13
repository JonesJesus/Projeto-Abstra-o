public class SistemaHospital {
    public static void main(String[] args) {
        PacienteInternado paciente1 = new PacienteInternado("Jennifer Grijo", 18, "Femenino","158748987", "2197854784","101","Jones Felipe");
        PacienteInternado paciente2 = new PacienteInternado("Debora Grijo", 36,"Femenino", "158744889","2147859878","102","Jones Felipe");
        PacienteInternado paciente3 = new PacienteInternado("Vilson Junior", 35, "Masculino", "5875458774", "2154896658", "103", "Jones Felipe");

        paciente1.realizarExame();
        paciente2.realizarExame();
        paciente3.realizarExame();
    }
}
