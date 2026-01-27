//v0.02

package notescalcu;
import java.awt.Color;
import notescalcu.entities;
import java.awt.Component;
import java.awt.Font;
import java.util.Scanner;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class NotesCalcu {
    public static void main(String[] args) {
        entities x, y, z, p, n, a, entities;
        Scanner sc = new Scanner(System.in);
        JFrame janela = new JFrame();
        JPanel painel = new JPanel();
        painel.setOpaque(true);
        painel.setBackground(new Color(50, 50, 50));
        painel.setLayout(null);
        
        
        
        x = new entities();
        y = new entities();
        z = new entities();
        p = new entities();
        n = new entities();
        a = new entities();
        entities = new entities();
        
        //campo das labels
        JLabel labelN1 = new JLabel("Nota 1:");
        labelN1.setBounds(100, 110, 150, 30);
        labelN1.setForeground(Color.WHITE);
        painel.add(labelN1);
        JLabel labelN2 = new JLabel("Nota 2:");
        labelN2.setForeground(Color.WHITE);
        labelN2.setBounds(100, 170, 150, 30);
        painel.add(labelN2);
        JLabel labelN3 = new JLabel("Nota 3:");
        labelN3.setBounds(100, 230, 150, 30);
        labelN3.setForeground(Color.WHITE);
        painel.add(labelN3);
        JLabel labelTitle = new JLabel("Calculadora de Notas 0.02v");
        labelTitle.setBounds(70, 50, 300, 30);
        labelTitle.setForeground(Color.WHITE);
        labelTitle.setFont(new Font("Arial",Font.BOLD,14));
        painel.add(labelTitle);
        JLabel labelDesc = new JLabel("Insira nos espaços abaixos, \nnotas de 0 a 10:");
        labelDesc.setBounds(70, 70, 300, 30);
        labelDesc.setForeground(Color.WHITE);
        painel.add(labelDesc);
        
        //campo do usuario
        JTextField campoN1 = new JTextField();
        campoN1.setBounds(100,140,100,30);
        painel.add(campoN1);
        JTextField campoN2 = new JTextField();
        campoN2.setBounds(100,200,100,30);
        painel.add(campoN2);
        JTextField campoN3 = new JTextField();
        campoN3.setBounds(100,260,100,30);
        painel.add(campoN3);
        JLabel labelResult = new JLabel("Resultado:");
        labelResult.setBounds(100, 400, 150, 30);
        labelResult.setForeground(Color.WHITE);
        painel.add(labelResult);
        JLabel labelF = new JLabel(" ");
        labelF.setBounds(100, 415, 400, 30);
        labelF.setForeground(Color.WHITE);
        painel.add(labelF);
        JLabel labelF2 = new JLabel("Media Aritimetica ");
        labelF2.setForeground(Color.WHITE);
        labelF2.setBounds(100, 445, 150, 30);
        painel.add(labelF2);
        JLabel labelF1 = new JLabel(" ");
        labelF1.setForeground(Color.WHITE);
        labelF1.setBounds(100, 460, 150, 30);
        painel.add(labelF1);
        
        
                
        
        
        //add e criar botao
        JButton botao = new JButton("Realizar Cálculos");
        botao.setBounds(100, 500, 200, 30);
        botao.setBackground(new Color(60,60,60));
        botao.setForeground(Color.WHITE);
        painel.add(botao);
        botao.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                x.n1 = Double.parseDouble(campoN1.getText());
                y.n2 = Double.parseDouble(campoN2.getText());
                z.n3 = Double.parseDouble(campoN3.getText());
                
                labelF.setText(p.notesVerification(x, y, z));
                labelF1.setText(""+p.notesMedian(x, y, z));
                try {
                    
                    
                     entities.save(p.notesVerification(x, y, z), p.notesMedian(x, y, z));
                } catch (Exception ex) {
                    System.getLogger(NotesCalcu.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
                campoN1.setText("");
                campoN2.setText("");
                campoN3.setText("");
                
            }});
        
        //define janela
        janela.setContentPane(painel);
        janela.setForeground(Color.BLACK);
        janela.setLayout(null);
        janela.setBounds(350, 55, 400, 600);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        janela.setVisible(true);
    }
    
}
