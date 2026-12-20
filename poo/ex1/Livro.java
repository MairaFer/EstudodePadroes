public class Livro{

    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro(String titulo, String autor, int anoPublicacao){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    public Livro() {
        this.disponivel = true;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public int getAnoPublicacao(){
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao){
        this.anoPublicacao = anoPublicacao;
    }

    public boolean isDisponivel(){
        return disponivel;
    }

    public void emprestar(){
        if(disponivel){
            disponivel = false;
            System.out.println("Livro emprestado");
        }else{
            System.out.println("Livro não disponivel");
        }
       
    }
    public void devolver(){
        if(disponivel){
            System.out.println("Livro ja devolvido");
        } else {
        disponivel = true;
        System.out.println("Livro devolvido");
        }
    
    }

    public void exibirInformacoes(){
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano de Publicação: " + anoPublicacao);
        System.out.println("Está disponível? " + disponivel);
    }

}