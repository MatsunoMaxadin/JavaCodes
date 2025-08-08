public class testandoMetodo {

public static void main (String [] args) {

employer empregado = new employer();

empregado.setName("Max");
empregado.setAge(18);
empregado.setMoney(new double[]{600, 200, 300, 300});

empregado.displayData();
    
    empregado.mediaMoney();
    

}

}