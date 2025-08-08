
public class Time {
    
    private String name;
    private Jogador[] jogadores;
    
    
    public Time(String name){
        
        this.name = name;
        
        
    }
    
    public void setJogadores(Jogador[] jogadores){
        
        this.jogadores = jogadores;
    }
        public String getName(){
            
            return this.name;
        }
        
        public void printAll(){
            System.out.println("Nome do time: " + this.name);
            for (Jogador jogador: jogadores) {
                
                System.out.println("Atacante: " + jogador.getName());
            }
                
            
        }
    
    
}