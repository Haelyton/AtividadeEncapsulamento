package ExercicioEncapsulamento.Exercicio02;

public class Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome) {
        this.nome = nome;
        this.nota = 0;
    }

    public void adicionarNota(double valor) {
        if (valor > 0 && valor <= 10) {
            this.nota += valor;
            if (this.nota > 10) {
                this.nota = 10; // Limita a nota ao máximo 10
            }
        } else {
            System.out.println("Nota inválida para adicionar.");
        }
    }

    // Retirar nota (só se tiver nota suficiente)
    public void retirarNota(double valor) {
        if (valor > 0 && this.nota >= valor) {
            this.nota -= valor;
        } else {
            System.out.println("Não há nota suficiente para retirar ou valor inválido.");
        }
    }

    // Consultar nota
    public double consultarNota() {
        return this.nota;
    }
}
