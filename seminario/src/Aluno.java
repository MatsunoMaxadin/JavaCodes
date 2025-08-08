
public class Aluno {
    private String name;
    private int age;
    private String seminario;
    
    public Aluno(String name, int age){
        
        this.name = name;
        this.age = age;
    }
    
    public void printAll() {
        
        System.out.println("nome: " + this.name);
        System.out.println("Idade: " + this.age);
        System.out.println("Seminário: " + this.seminario);
        
    }
    
    public void setSeminario (Seminario seminario){
        
        this.seminario = seminario.getTitle();
    }
    
    public String getName()
    {
        
        return this.name;
    }
    
    public int getAge(){
        
        return this.age;
    }
}