public class PacienteInternado extends Paciente{
    //atributos
    private String quarto;
    private String enfermeiroResponsavel;

    //construtor
    public PacienteInternado(String nome, int idade, String sexo, String cpf, String telefone, String quarto, String enfermeiroResponsavel){
        super(nome, idade, sexo, cpf, telefone);
        this.quarto = quarto;
        this.enfermeiroResponsavel = enfermeiroResponsavel;

    }
    //implementação personalizada do metodo realizarExame() conforme necessidade da classe PacienteInternado.
    public void realizarExame(){
        System.out.println("O paciente " + nome + " está sendo monitorado no quarto " +quarto + ".");
    }
}
