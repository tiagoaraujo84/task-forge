package Modulo01.Exercicios;

public class Exercicio01 {
    static void main() {
        int idade = Integer.parseInt(IO.readln("sua idade: "));

        if(idade >= 18){
            IO.println("Você é maior de idade.");
        }else {
            IO.println("Você é menor de idade.");
        }
    }
}

