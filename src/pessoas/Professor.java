    package pessoas;

import recursos.Projetor;
    
import pessoas.Funcionario;

    public class Professor extends Funcionario {

        protected String disciplina;

        public Professor(String nome, int idade, String cpf, String setor, String disciplina) {

            super(nome, idade, cpf, setor);
            this.disciplina = disciplina;
        }

        @Override
        public void trabalhar() {
            System.out.println(nome + " ministra " + disciplina);
        }

        public void darAula(Projetor projetor) {
            projetor.ligar();
            System.out.println(nome + " iniciou a aula.");
        }

        @Override
        public void apresentar() {
            super.apresentar();
            System.out.println("Setor: " + setor);
            System.out.println("Disciplina: " + disciplina);
        }
    }
