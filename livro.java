public class livro {

    public String titulo;
    public int paginas;
    public String descricao;

    public livro(String titulo, int paginas, String descricao) {
        this.titulo = titulo;
        this.paginas = paginas;
        this.descricao = descricao;
    }

    public void abrir(){
        IO.println("Ser aberto");
    }

}
