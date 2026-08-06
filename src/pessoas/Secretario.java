package pessoas;

import pessoas.Funcionario;

public class Secretario extends Funcionario {

    public Secretario(String nome, int idade, String cpf) {
        super(nome, idade, cpf, "Secretaria");
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " atende alunos e professores.");
    }
}
