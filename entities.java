package notescalcu;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class entities {
    public String name;
    public double n1;
    public double n2;
    public double n3;
    public boolean v;
    static int i=1;
    public void save(String notes, double medi)throws Exception {
        
       
        
       
        String caminhoArc = "aluno"+i+".txt";   
        
        FileWriter filewriter = new FileWriter(caminhoArc);
        BufferedWriter escritor = new BufferedWriter(filewriter);
       
        escritor.write("Aluno: ");
        escritor.newLine();
        escritor.write(notes);
        escritor.newLine();
        escritor.write("A media das notas: "+medi);
        escritor.close();
        i++;
        
        
        
    }
    
    
    
    public String notesVerification(entities a, entities b, entities c){
        double result = a.n1+b.n2+c.n3;
        if(a.n1>=0 && a.n1 <=10 && b.n2>=0 && b.n2 <=10 && c.n3>=0 && c.n3 <=10 && result>=18){
            return " Nota Final = "+ result + "\n APROVADO ";
 
        }else if(a.n1<=0 || a.n1>=10 ||b.n2<=0 ||b.n2>=10 ||c.n3<=0 ||c.n3>=10){
            return"Digite uma nota valida!";
        }
        else{
            return "Nota Final = "+result +"\n Reprovado "+"\n Faltou "+(18-result);
        }
        
    }
    public double notesMedian (entities a, entities b, entities c){
        double result = (a.n1+b.n2+c.n3)/3;
        if(a.n1>=0 && a.n1 <=10 && b.n2>=0 && b.n2 <=10 && c.n3>=0 && c.n3 <=10){
            return result;
 
        }else if(a.n1<=0 || a.n1>=10 ||b.n2<=0 ||b.n2>=10 ||c.n3<=0 ||c.n3>=10){
            return 0;
            
    }
        return 0;
    }
}
