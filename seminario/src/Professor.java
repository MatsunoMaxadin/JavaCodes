
public class Professor {
    private String name;
    private String subject;
    private Seminario[] seminarios;
    
    public Professor (String name, String subject){
        
        this.name = name;
        this.subject = subject;
        
    }
    
    public void printAll () {
        
        System.out.println("nome: " + this.name);
        System.out.println("Matéria: " + this.subject);
        
        for (Seminario seminario: seminarios){
            
            System.out.println("Seminário: " + seminario.getTitle());
        }
    }
    
    public void setSeminario(Seminario[] seminario){
        
        this.seminarios = seminario;
    }
    
    public String getName() {
        
        return this.name;
    }
    
    public String getSubject() {
        
        return this.subject;
    }
    
    
    
    
}