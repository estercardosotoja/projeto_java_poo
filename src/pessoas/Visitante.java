package pessoas;

import pessoas.Pessoa;

public final class Visitante extends Pessoa {

    public Visitante(String nome, int idade, String cpf) {
        super(nome, idade, cpf);
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " esta visitando a escola.");
    }
}
