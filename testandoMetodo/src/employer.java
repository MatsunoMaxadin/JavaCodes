public class employer {


private String name;
private int age;
private double[] money;
    
    public void setName(String name){
        
        this.name = name;
    }
    
    public void setAge (int age){
        
        this.age = age;
    }
    
    public void setMoney (double[] money){
        
        this.money = money;
    }
    
    public String getName () {
        
        return name;
    }
    
    public int getAge () {
        
        return age;
    }
    
    public double[] getMoney() {
        
        return money;
    }


public void displayData() {

System.out.println("nome: " + this.name);
System.out.println("idade: " + this.age);

    int i = 1;
for (double num: this.money) {
    
    
System.out.println("salário " + i + ": " + num);
    
    i++;
}
    
}
    
    public void mediaMoney() {
        
        double media = 0;
        double soma = 0;
        
        for (double num: this.money) {
            
            soma += num;
        
            
        }
        
        media = soma /this.money.length;
        
        System.out.println(" A média dos salários é de:" + media);
        
        
        
        
        
    }






}