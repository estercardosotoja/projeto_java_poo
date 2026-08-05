package escola;

public class Escola {

    public static void main(String[] args) {

        Aluno aluno = new Aluno(
                "Joao",
                16,
                "09876543212",
                "2025001",
                "1 A");

        Professor professor = new Professor(
                "Carlos",
                40,
                "12345678910",
                "Ensino",
                "Matematica");

        Diretor diretor = new Diretor(
                "Maria",
                55,
                "11111111111");

        Secretario secretario = new Secretario(
                "Pedro",
                38,
                "22222222222");

        Visitante visitante = new Visitante(
                "Ana",
                28,
                "33333333333");

        aluno.apresentar();
        aluno.trabalhar();

        System.out.println();

        professor.apresentar();
        professor.trabalhar();

        System.out.println();

        diretor.apresentar();
        diretor.trabalhar();

        System.out.println();

        secretario.apresentar();
        secretario.trabalhar();

        System.out.println();

        visitante.apresentar();
        visitante.trabalhar();
    }
}
