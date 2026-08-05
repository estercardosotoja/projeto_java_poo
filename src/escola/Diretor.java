package escola;

public class Diretor extends Professor {

    public Diretor(String nome, int idade, String cpf) {
        super(nome, idade, cpf,
                "Direcao",
                "Gestao Escolar");
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " administra toda a escola.");
    }
}
