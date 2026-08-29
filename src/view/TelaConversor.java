package view;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import model.Conversor;
import controller.ConversorController;
public class TelaConversor {
    public TelaConversor(){
        JFrame tela = new JFrame("Sistema Conversor de Moedas");
        tela.setSize(640, 550);
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setLocationRelativeTo(null);

        JPanel painel = new JPanel();
        painel.setLayout(null);

        JLabel lblTitulo = new JLabel("Conversão de Reais para Dólar"); // Primeiro titulo para a conversão de reais para dolar
        lblTitulo.setBounds(20, 20, 200, 30);

        JLabel lblReais = new JLabel("Valor em Reais:");
        lblReais.setBounds(15, 60, 200, 30);
        JTextField txtReais = new JTextField();                     // Primeira caixa de texto e texto para essa ação
        txtReais.setBounds(150, 60, 200, 30);

        JLabel lblCota = new JLabel("Cotação do dólar:");
        lblCota.setBounds(15, 100, 200, 30);    // Caixa para a cotação do olar
        JTextField txtCota = new JTextField();
        txtCota.setBounds(150, 100, 200, 30);

        JButton btnConvDolar = new JButton("Converter para Dólar");     // Botão que executa a primeira ação
        btnConvDolar.setBounds(150, 150, 200, 30);

        //============================================================================================================================

        JLabel lblTitulo2 = new JLabel("Conversão de Dólar para Reais");        // Segundo titulo para conversão de dolar para reais
        lblTitulo2.setBounds(20, 200, 200, 30);

        JLabel lblDolar = new JLabel("Valor em Dólar:");
        lblDolar.setBounds(15, 240, 200, 30);
        JTextField txtDolar = new JTextField();                         // Segunda caixa de texto e texto para ação
        txtDolar.setBounds(150, 240, 200, 30);

        JLabel lblCota2 = new JLabel("Cotação do Real:");
        lblCota2.setBounds(15, 280, 200, 30);       // Caixa para cotação do real
        JTextField txtCota2 = new JTextField();
        txtCota2.setBounds(150, 280, 200, 30);

        JButton btnConvertReais = new JButton("Converter para Reais");  // Botão que executa a segunda ação
        btnConvertReais.setBounds(150, 330, 200, 30);

        JTextArea areaResultado = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBounds(380, 60, 200, 400);
        areaResultado.setEditable(false);

        ConversorController controller = new ConversorController();
        btnConvDolar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Conversor convDolar = controller.conversor(
                            Integer.parseInt(txtReais.getText()),
                            Integer.parseInt(txtCota.getText())
                    );
                    areaResultado.append(convDolar.getResutadoDolar());
                    System.out.println(convDolar.getResutadoDolar());
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Digite valores válidos");
                }
            }
        });
        ConversorController controller2 = new ConversorController();
        btnConvertReais.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Conversor convReais = controller2.conversor(
                            Integer.parseInt(txtDolar.getText()),
                            Integer.parseInt(txtCota2.getText())
                    );
                    areaResultado.append(convReais.getResultadoReal());
                    System.out.println(convReais.getResultadoReal());
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Digite valores válidos");
                }
            }
        });

        painel.add(lblTitulo);

        painel.add(lblReais);
        painel.add(txtReais);

        painel.add(lblCota);
        painel.add(txtCota);

        painel.add(btnConvDolar);

        painel.add(lblTitulo2);

        painel.add(lblDolar);
        painel.add(txtDolar);

        painel.add(lblCota2);
        painel.add(txtCota2);

        painel.add(btnConvertReais);

        painel.add(scroll);

        tela.add(painel);
        tela.setVisible(true);



    }
}
