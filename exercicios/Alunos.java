public class Alunos {
    private (String nome) {
    private int nota1;
    private int nota2;
    private int provaFinal;

    } 
    public Disciplina(String nome) {
        this.nome = nome;
        this.nota1 = 0;
        this.nota2 = 0;
        this.provaFinal = 0;

    }
    public int getNota1() {
        return nota1;
    }
    public void setNota1(int nota1) {
        if nota1 >= 0 && nota1 <= 100 {
            this.nota1 = nota1;
    }
    public int Mediaparcial() {
        return (this.nota1 * 2 + this.nota2 * 3) / 5;
    }
    public int mediaFinal() {
        return (mediaParcial() + provaFinal) / 2;

    }
    
    }
