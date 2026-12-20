public class Main {
    public static void main(String[] args) {
        
        Livro livro1 = new Livro("Percy Jacksom", "Rick Riordan", 2004);
        Livro livro2 = new Livro();

        livro2.setAutor("Rick Riordan");
        livro2.setTitulo("herois do olimpo");
        livro2.setAnoPublicacao(2010);

        livro1.exibirInformacoes();
        livro2.exibirInformacoes();
        livro2.emprestar();
        livro2.exibirInformacoes();
    }
}
