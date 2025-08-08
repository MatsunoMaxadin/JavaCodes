
public class Main {
    
    public static void main(String[] args) {
        
        Time time = new Time("Bastard");
        Jogador jogador1 = new Jogador("Isagi");
            Jogador jogador2 = new Jogador("Kaiser");
                Jogador[] jogadores = {jogador1, jogador2};
                     
                    time.setJogadores(jogadores);
                     jogador1.setTime(time);
                        jogador2.setTime(time);
                        
                        System.out.println("----Time----");
                        time.printAll();
                    System.out.println("----Jogador 1");
                jogador1.printAll();
                System.out.println("----Jogador 2");
                jogador2.printAll();
                
                       
                        
                        
                    
        
        
        
    }
    
}