package ExercicioEncapsulamento.Exercicio03;

public class Animal {
    private String nome;
    private String especie;

    public Animal(String nome, String especie) {
        this.nome = nome;
        this.especie = especie;
    }

    // Método para consultar nome e espécie (retorna String com as duas info)
    public String consultarNomeEEspecie() {
        return "Nome: " + this.nome + ", Espécie: " + this.especie;
    }

    // Método para mudar o nome (não aceita nome vazio)
    public void mudarNome(String novoNome) {
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            this.nome = novoNome;
        } else {
            System.out.println("Nome inválido. Não pode ser vazio.");
        }
    }
}
