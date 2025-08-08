
public class Jogador {
    
    private String name;
    private Time time;
    
    public Jogador (String name){
        
        this.name = name;
    }
    
    public void printAll() {
        
        System.out.println("Jogador: " + getName());
        System.out.println("Time: " + time.getName());
    }
    
    public void setTime (Time time){
        
        this.time = time;
    }
    
    public String getName (){
        
        return this.name;
    }
    
    public Time getTime() {
        return this.time;
    }
    
    
    
}