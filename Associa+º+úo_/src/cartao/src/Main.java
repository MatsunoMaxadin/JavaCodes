
public class Main {
    
    public static void main(String[] args) {
        comprador Matsuno = new comprador("Max",tipoPagamento.DEBITO);
            comprador Matsu = new comprador("Vagabunda",tipoPagamento.CREDITO);
                
                Matsuno.printAll();
            Matsu.printAll();
    }
    
}