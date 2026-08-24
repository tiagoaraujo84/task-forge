package Modulo01.Exercicios;

public class Exercicio02 {
    static void main() {
        int n = Integer.parseInt(IO.readln("Número: "));

        for (int i = 1; i <= 10 ; i++) {
            IO.println(n + " x " + i + " = " + (n * i));
        }
    }
}
