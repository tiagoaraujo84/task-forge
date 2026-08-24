package Modulo01.Exercicios;

public class Exercicio04 {
    static void main() {
        String op = IO.readln("Escolha: ");
        switch (op) {
            case "1":
                IO.println("Bom dia!");
                break;
            case "2":
                IO.println("Boa tarde!");
                break;
            case "3":
                IO.println("Boa noite!");
                break;
            default:
                IO.println("Opção Inválida!");
        }
    }
}
