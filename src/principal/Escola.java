package principal;

import pessoas.Aluno;
import pessoas.Diretor;
import pessoas.Professor;
import pessoas.Secretario;
import pessoas.Visitante;
import gerenciamento.Cadastro;

public class Escola {

    public static void main(String[] args) {

        Cadastro cadastro = new Cadastro();

        Aluno aluno1 = new Aluno(
                "João",
                16,
                "111",
                "2025001",
                "1A");

        Aluno aluno2 = new Aluno(
                "Maria",
                17,
                "222",
                "2025002",
                "1A");

        cadastro.adicionarAluno(aluno1);
        cadastro.adicionarAluno(aluno2);

        cadastro.listarAlunos();
    }
}
