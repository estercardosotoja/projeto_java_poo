package gerenciamento;

import pessoas.Aluno;

public class Cadastro {

    private Aluno[] alunos;
    private int quantidade;

    public Cadastro() {
        alunos = new Aluno[10];
        quantidade = 0;
    }

    public void adicionarAluno(Aluno aluno) {

        if (quantidade < alunos.length) {
            alunos[quantidade] = aluno;
            quantidade++;
        } else {
            System.out.println("Cadastro cheio.");
        }

    }

    public void listarAlunos() {

        for (int i = 0; i < quantidade; i++) {
            alunos[i].apresentar();
            System.out.println("-------------------");
        }

    }

}