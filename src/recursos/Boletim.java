package recursos;

public class Boletim {

    private double nota1;
    private double nota2;
    private double media;

    public Boletim() {
        this.nota1 = 0;
        this.nota2 = 0;
        this.media = 0;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
        calcularMedia();
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
        calcularMedia();
    }

    public double getMedia() {
        return media;
    }

    private void calcularMedia() {
        media = (nota1 + nota2) / 2;
    }

    public void apresentar() {
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Media: " + media);
    }
}