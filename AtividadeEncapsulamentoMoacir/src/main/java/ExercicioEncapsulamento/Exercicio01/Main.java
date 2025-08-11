package ExercicioEncapsulamento.Exercicio01;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro();

        livro.setTitulo("Dom Casmurro");
        livro.setAutor("Machado de Assis");
        livro.setAno(1899);
        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Ano: " + livro.getAno());

        // Testando ano negativo
        livro.setAno(-2025); // Deve imprimir mensagem de erro e não alterar o ano
        System.out.println("Ano após tentar setar negativo: " + livro.getAno());

    }
}
