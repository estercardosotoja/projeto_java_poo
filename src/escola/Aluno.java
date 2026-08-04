package escola;

public class Aluno extends Pessoa{
    private String turma;
    private String matricula; 
    
    public Aluno(String nomeAluno, int idadeAluno, 
            String cpfAluno, String matricula, 
            String turma){
        super(nomeAluno, idadeAluno, cpfAluno);
        this.matricula = matricula;
        this.turma = turma; 
    }
    
    @Override
    public void apresentar (){
        super.apresentar();
        System.out.println("Matricula: " + matricula);
        System.out.println("Turma: " + turma);
    }

}