package pessoas;

import recursos.Boletim;
import pessoas.Pessoa;

public class Aluno extends Pessoa {

    private String turma;
    private String matricula;
    private Boletim boletim;

    public Aluno(String nome, int idade, String cpf,
            String matricula, String turma) {

        super(nome, idade, cpf);
        this.matricula = matricula;
        this.turma = turma;
        this.boletim = new Boletim();
    }

    public Boletim getBoletim() {
        return boletim;
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " esta estudando.");
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Matricula: " + matricula);
        System.out.println("Turma: " + turma);
    }
}