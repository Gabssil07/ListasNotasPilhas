import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        int n = Integer.parseInt(JOptionPane.showInputDialog("Quantidade de alunos:"));
        Pilha pilha = new Pilha(n);

        // Entrada de dados
        for (int i = 0; i < n; i++) {

            String nome = JOptionPane.showInputDialog("Nome do aluno:");

            double mat = Double.parseDouble(JOptionPane.showInputDialog("Nota Matemática:"));
            double port = Double.parseDouble(JOptionPane.showInputDialog("Nota Português:"));
            double geo = Double.parseDouble(JOptionPane.showInputDialog("Nota Geografia:"));
            double hist = Double.parseDouble(JOptionPane.showInputDialog("Nota História:"));
            double cien = Double.parseDouble(JOptionPane.showInputDialog("Nota Ciências:"));

            pilha.push(new Aluno(nome, mat, port, geo, hist, cien));
        }

        // Saída (pop)
        String resultado = "";

        while (!pilha.isEmpty()) {
            Aluno a = pilha.pop();

            resultado += "Nome: " + a.nome +
                    "\nMédia: " + String.format("%.1f", a.media()) +
                    "\nSituação: " + a.situacao();
        }

        JOptionPane.showMessageDialog(null, resultado);
    }
}
//trabalho realizado por Gabriela do Carmo Silva e Kaua Longhi Roddrigues