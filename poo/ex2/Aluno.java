package poo.ex2;

public class Aluno {
    private String nome;
    private String matricula;
    private String curso;
    private double nota1;
    private double nota2;

    public Aluno(String nome, String matricula, String curso){
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public double calcularMedia(){
        double notatotal = nota1 + nota2;
        return notatotal/2;
    }
    public void verificarSituacao(){
        double media = calcularMedia();
        if (media>=7) {
            System.out.println("Aprovado");            
        } else if (media<5) {
            System.out.println("Reprovado");
        }
        else {
            System.out.println("Recuperação");
        }
    }
    public void exibirDados(){
        System.out.println("Nome"+ nome);
        System.out.println("Media: "+ calcularMedia());
        verificarSituacao();
    }
}
