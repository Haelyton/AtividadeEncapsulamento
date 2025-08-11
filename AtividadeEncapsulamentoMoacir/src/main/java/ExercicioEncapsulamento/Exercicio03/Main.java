package ExercicioEncapsulamento.Exercicio03;

public class Main {
    public static void main(String[] args) {
        Animal pet = new Animal("Rex", "Cachorro");

        System.out.println(pet.consultarNomeEEspecie());

        pet.mudarNome("Max");
        System.out.println("Depois de mudar nome: " + pet.consultarNomeEEspecie());

        pet.mudarNome("");
        pet.mudarNome("  ");
        pet.mudarNome(null);
    }
}

