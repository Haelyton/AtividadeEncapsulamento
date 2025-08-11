package ExercicioEncapsulamento.Exercicio02;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João");

        aluno.adicionarNota(7.5);
        System.out.println("Nota após adicionar 7.5: " + aluno.consultarNota());

        aluno.adicionarNota(5);
        System.out.println("Nota após adicionar 5: " + aluno.consultarNota());

        aluno.adicionarNota(-2);
        aluno.adicionarNota(12);

        aluno.retirarNota(3);
        System.out.println("Nota após retirar 3: " + aluno.consultarNota());

        aluno.retirarNota(15);

        aluno.retirarNota(-1);
    }
}

