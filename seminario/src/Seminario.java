
public class Seminario {
    
    private String title;
    private Local local;
    private Aluno[] alunos;
    private Professor[] professores;
    
    public Seminario (String title){
        
        this.title = title;
    }
    
    public Seminario (String title, Local local){
        
        this(title);
        this.local = local;
    }
    
    public void initial (Aluno[] alunos, Professor[] professores) {
        
        this.alunos = alunos;
        this.professores = professores;
        
    }
    
    public void printAll () {
        
        System.out.println("Título: "+ this.title);
        
        System.out.println("Local: " + local.getAdd());
        
        System.out.println("alunos: ");
        for (Aluno aluno: alunos) {
            
            System.out.println("Aluno: " + aluno.getName());
            System.out.println("Idade: " + aluno.getAge());
        }
        
        System.out.println ("Professores: ");
        for (Professor professor: professores) {
            
            System.out.println("Professor: " + professor.getName());
            System.out.println("Matéria: " + professor.getSubject());
        }
            
        
        
    }
    
    public String getTitle() {
        
        return this.title;
    }
    
    
    
}