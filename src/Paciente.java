public abstract class Paciente {

    //atributos
    protected String nome;
    protected int idade;
    protected String sexo;
    protected String cpf;
    protected String telefone;

    //construtor
    public Paciente(String nome, int idade, String sexo, String cpf, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public abstract void realizarExame();
}
