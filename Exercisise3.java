package exercisise3;
import exercisise3.entities;
import java.awt.Font;
import java.util.Scanner;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Exercisise3 {
    public static void main(String[] args) {
        entities x, y, z, p, n;
        Scanner sc = new Scanner(System.in);
        JFrame janela = new JFrame();
        x = new entities();
        y = new entities();
        z = new entities();
        p = new entities();
        n = new entities();
        
        //campo das labels
        JLabel labelN1 = new JLabel("Nota 1:");
        labelN1.setBounds(100, 110, 150, 30);
        janela.add(labelN1);
        JLabel labelN2 = new JLabel("Nota 2:");
        labelN2.setBounds(100, 170, 150, 30);
        janela.add(labelN2);
        JLabel labelN3 = new JLabel("Nota 3:");
        labelN3.setBounds(100, 230, 150, 30);
        janela.add(labelN3);
        JLabel labelTitle = new JLabel("Calculadora de Notas 0.01v");
        labelTitle.setBounds(100, 50, 300, 30);
        labelTitle.setFont(new Font("Arial",Font.BOLD,14));
        janela.add(labelTitle);
        JLabel labelDesc = new JLabel("Insira nos espaços abaixos, \nnotas de 0 a 10:");
        labelDesc.setBounds(100, 70, 300, 30);
        janela.add(labelDesc);
        
        //campo do usuario
        JTextField campoN1 = new JTextField();
        campoN1.setBounds(100,140,100,30);
        janela.add(campoN1);
        JTextField campoN2 = new JTextField();
        campoN2.setBounds(100,200,100,30);
        janela.add(campoN2);
        JTextField campoN3 = new JTextField();
        campoN3.setBounds(100,260,100,30);
        janela.add(campoN3);
        JLabel labelResult = new JLabel("Resultado:");
        labelResult.setBounds(100, 400, 150, 30);
        janela.add(labelResult);
        JLabel labelF = new JLabel(" ");
        labelF.setBounds(100, 415, 400, 30);
        janela.add(labelF);
         JLabel labelF2 = new JLabel("Media Aritimetica ");
        labelF2.setBounds(100, 445, 150, 30);
        janela.add(labelF2);
        JLabel labelF1 = new JLabel(" ");
        labelF1.setBounds(100, 460, 150, 30);
        janela.add(labelF1);
        
        //add e criar botao
        JButton botao = new JButton("Realizar Cálculos");
        botao.setBounds(100, 500, 200, 30);
        janela.add(botao);
        botao.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                x.n1 = Double.parseDouble(campoN1.getText());
                y.n2 = Double.parseDouble(campoN2.getText());
                z.n3 = Double.parseDouble(campoN3.getText());
                labelF.setText(p.notesVerification(x, y, z));
                labelF1.setText(""+p.notesMedian(x, y, z));
                campoN1.setText("");
                campoN2.setText("");
                campoN3.setText("");
            }});
        
        //define janela
        janela.setLayout(null);
        janela.setBounds(350, 55, 400, 600);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }
    
}
