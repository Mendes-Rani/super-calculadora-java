package main;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int i = teclado.nextInt();

        //resto da divisao
        int resto = i % 2;

        //elevado ao cubo
        float elevCub = (float) Math.pow(i, 3);

        //raiz quadrada
        float raizQuad = (float) Math.sqrt(i);

        //raiz cubica
        float raizCub = (float) Math.cbrt(i);

        //valor absoluto
        int vlrAbs = Math.abs(i);

        System.out.printf("O número [%d] digitado, tem os respectivos valores em cada operação:\n", i);
        System.out.printf("O resto da divisão de %s por 2 é: %s \n", i, resto);
        System.out.printf("%s elevado ao cubo é: %.2f \n", i, elevCub);
        System.out.printf("A raiz quadrada de %s é: %.2f \n", i, raizQuad);
        System.out.printf("A raiz cubica de %s é: %.2f \n", i, raizCub);
        System.out.printf("O valor absoluto de %s é: %s \n", i, vlrAbs);


    }
}
