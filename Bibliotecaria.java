public class Bibliotecaria {

    public String nome;
    public String turno;
    public String cpf;

    public Bibliotecaria(String nome, String turno, String cpf) {
        this.nome = nome;
        this.turno = turno;
        this.cpf = cpf;
    }

   public void emprestar(){
       IO.println("livro emprestado");

   }
}
