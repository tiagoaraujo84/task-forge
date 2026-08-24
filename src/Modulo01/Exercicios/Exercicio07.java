package Modulo01.Exercicios;

public class Exercicio07 {
    static void main() {
        int palpite = Integer.parseInt(IO.readln("Palpite: "));;
        int numero = 7;

        while (palpite != numero){
            if (palpite < numero) {
            IO.println("É Menor!");
        }else {
            IO.println("É maior!");
        }
            palpite = Integer.parseInt(IO.readln("Palpite: "));
        }
        IO.println("Acertou!");
    }
}
