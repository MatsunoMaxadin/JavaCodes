
public enum tipoPagamento {
    
    DEBITO(1){
        
        public double calcDiscount (double valor){
            
            return valor * 0.90;
        }
    },
    CREDITO(2){
        public double calcDiscount (double valor){
            
            return valor * 0.95;
        }
    };
    
    public int num;
    
    private tipoPagamento(int num){
        
        this.num = num;
    }
    public double calcDiscount (double valor){
        
        return 0;
        
    }
    
    
    
    
}