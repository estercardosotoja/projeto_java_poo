package gerenciamento;

import java.util.ArrayList;
import pessoas.Aluno;

public class Cadastro {
    public ArrayList<Aluno> alunos;
    
    public Cadastro(){
        this.alunos = new ArrayList<>();
    }
    public void cadastroAluno(Aluno novoAluno){
        this.alunos.add(novoAluno);
    }
    public void removerAluno(Aluno removerAluno){
        this.alunos.add(removerAluno);
    }
    
    public void listarAlunos() {
        if (this.alunos.isEmpty()){
            System.out.println("Não há alunos cadastrados!");
            return ;
        } else {
            for (Aluno aluno: alunos){
                aluno.apresentar();
                System.out.println(" ---------------- ");
            }
        }
    }
    
}