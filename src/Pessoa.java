public class Pessoa {
    String nome;
    int idade;
    String time;

    // método para apresentar a pessoa
    void apresentar() {
        System.out.println(
                "Olá, meu nome é " + nome +
                        ", tenho " + idade + " anos" +
                        " e torço para o " + time + "."
        );
    }

    // método para verificar se a pessoa é maior de idade
    void verificarIdade() {
        if (idade >= 18) {
            System.out.println(nome + " é maior de idade");
        } else {
            System.out.println(nome + " é menor de idade");
        }
    }
}
