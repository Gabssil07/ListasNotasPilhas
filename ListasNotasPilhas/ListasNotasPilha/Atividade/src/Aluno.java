public class Aluno {
    String nome;
    double mat, port, geo, hist, cien;

    public Aluno(String nome, double mat, double port, double geo, double hist, double cien) {
        this.nome = nome;
        this.mat = mat;
        this.port = port;
        this.geo = geo;
        this.hist = hist;
        this.cien = cien;
    }

    public double media() {
        return (mat + port + geo + hist + cien) / 5;
    }

    public String situacao() {
    if (mat >= 6 && port >= 6 && geo >= 6 && hist >= 6 && cien >= 6) {
        return "Aprovado";
    } else if (media() >= 6) {
        return "Recuperação";
    } else {
        return "Reprovado";
    }
    }
}

//trabalho realizado por Gabriela do Carmo Silva e Kaua Longhi Roddrigues