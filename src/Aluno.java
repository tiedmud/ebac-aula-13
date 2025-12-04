public class Aluno {
    int matricula;
    String nome;
    int idade;
    float[] nota = new float[3];

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float[] getNota() {
        return nota;
    }

    public float getMedia() {
        float media = 0;
        media = (this.nota[0] + this.nota[1] + this.nota[2]) / 3;
        return media;
    }

    public void setNota(float nota1, float nota2, float nota3) {
        this.nota[0] = nota1;
        this.nota[1] = nota2;
        this.nota[2] = nota3;
    }

    @Override
    public String toString() {
        return "Aluno{" + "matricula=" + String.valueOf(this.matricula) + ", nome=" + this.nome + ", idade=" + String.valueOf(this.idade) + ", " +
                ", nota1=" + String.valueOf(this.nota[0]) + ", nota2=" + String.valueOf(this.nota[1]) + ", nota3=" + String.valueOf(this.nota[2]) + "}";
    }
}
