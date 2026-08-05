public class usuario {

    public String nome;
    public int idade;
    public String cpf;

    public usuario(String nome, int idade, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }

    public void fazerLogin() {
        IO.println("Fez o login");
    }
}

