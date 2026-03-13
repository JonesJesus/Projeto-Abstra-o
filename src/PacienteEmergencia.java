public class PacienteEmergencia extends Paciente{
    //atributos
    private String sintoma;

    //construtor
    public PacienteEmergencia(String nome, int idade, String sexo, String cpf, String telefone, String sintoma) {
        super(nome, idade, sexo, cpf, telefone);
        this.sintoma = sintoma;
    }
    //implementação personalizada do metodo realizarExame() conforme necessidade da classe PacienteEmergencia
    public void realizarExame(){
        System.out.println("O paciente " + nome + " está sendo atendido de emergência devido a " + sintoma + ".");
    }

}
