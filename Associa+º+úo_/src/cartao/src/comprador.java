
public class comprador {
    public String name;
    public tipoPagamento tipopagamento;
    
    public comprador (String name, tipoPagamento tipopagamento) {
        
        this.name = name;
        this.tipopagamento = tipopagamento;
    }
    
    public void printAll() {
        System.out.println(this.name);
        System.out.println(this.tipopagamento);
        System.out.println(this.tipopagamento.calcDiscount(100));
        System.out.println(this.tipopagamento.num);
    }
    
    
    
}