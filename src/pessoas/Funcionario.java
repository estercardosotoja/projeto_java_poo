package pessoas;

import pessoas.Pessoa;

public class Funcionario extends Pessoa {

    protected String setor;

    public Funcionario(String nome, int idade, String cpf, String setor) {
        super(nome, idade, cpf);
        this.setor = setor;
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Setor: " + setor);
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " trabalha no setor " + setor);
    }
}
