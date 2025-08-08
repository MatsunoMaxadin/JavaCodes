
public class Main {
    
    public static void main(String[] args) {
        
        Local local1 = new Local("Barra");
        Local local2 = new Local("Pituba");
        Local local3 = new Local("Paralela");
        
        Seminario seminario1 = new Seminario("Artes",local1);
        Seminario seminario2 = new Seminario("matematica");
        
        Aluno aluno1 = new Aluno("Max", 18);
        Aluno aluno2 = new Aluno("Amanda", 19);
        Aluno aluno3 = new Aluno ("José", 30);
        
        Professor professor1 = new Professor("Glória", "Filosofia");
        Professor professor2 = new Professor ("Cecilia", "exatas");
        
        Aluno [] alunos = {aluno1, aluno2};
        Professor[] professores = {professor1, professor2};
        Seminario [] seminarios = {seminario1, seminario2};
        
        professor1.setSeminario(seminarios);
        aluno1.setSeminario(seminario1);
        
        seminario1.initial(alunos, professores);
        
        seminario1.printAll();
        System.out.println("---------");
        professor1.printAll();
        System.out.println("---------");
        aluno1.printAll();
        System.out.println("---------");
    }
    
}