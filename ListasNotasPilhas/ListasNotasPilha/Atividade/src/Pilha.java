public class Pilha {
    private Aluno[] pilha;
    private int topo;

    public Pilha(int tamanho) {
        pilha = new Aluno[tamanho];
        topo = -1;
    }

    public boolean push(Aluno a) {
        if (topo == pilha.length - 1) {
            return false;
        }
        pilha[++topo] = a;
        return true;
    }

    public Aluno pop() {
        if (topo == -1) {
            return null;
        }
        return pilha[topo--];
    }

    public boolean isEmpty() {
        return topo == -1;
    }
}
//trabalho realizado por Gabriela do Carmo Silva e Kaua Longhi Roddrigues