package Modulo01.Exercicios;

public class Exercicio05 {
    static void main() {
    Double notaFinal = Double.parseDouble(IO.readln("Informe a sua nota: "));

        if (notaFinal >= 7) {
            IO.println("Aprovado!");
        } else if (notaFinal >= 5 && notaFinal <= 6.9) {
            IO.println("Recuperação!");
            }else {
            IO.println("Reprovado!");
        }
    }
}
