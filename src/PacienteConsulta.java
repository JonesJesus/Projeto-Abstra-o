public class PacienteConsulta extends Paciente{
    //atributos
    private String especialidade;
    private String medicoResponsavel;

    //construtor
    public PacienteConsulta(String nome, int idade, String sexo, String cpf, String telefone, String especialidade, String medicoResponsavel) {
        super(nome, idade, sexo, cpf, telefone);
        this.especialidade = especialidade;
        this.medicoResponsavel = medicoResponsavel;
    }

    //implementacoo personalizada do metodo realizarExame() conforme necessidade da classe PacienteConsulta()

    @Override
    public void realizarExame() {
        System.out.println("O paciente " + nome + " está sendo examinado pelo médico " + medicoResponsavel + ".");
    }
}
