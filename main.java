package Atividade04;

public class main {
    public static int somar (int num1, int num2){
     return num1 + num2;
    }
    public static int sub (int num1, int num2){
        return num1 - num2;
    }
    public static int multi (int num1, int num2) {
        return num1 * num2;
    }
    public static int div (int num1, int num2) {
        return num1 / num2;
    }

    public static int expo (double num1, double num2) {
        return (int) Math.pow(num1, num2);
    }

    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]);
        String operacao = args[1];
        int num2 = Integer.parseInt(args[2]);

        switch (operacao){
            case "+" -> System.out.printf("O resultado da soma é: %d", somar(num1,num2));
            case "-" -> System.out.printf("O resultado da subtração é: %d", sub(num1,num2));
            case "*" -> System.out.printf("O resultado da multiplicação é: %d", multi(num1,num2));
            case "/" -> System.out.printf("O resultado da divisão é: %d", div(num1,num2));
            case "^" -> System.out.printf("O resultado da exponenciação  é: %d", expo(num1,num2));
        }


    }
}
