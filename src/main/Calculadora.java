// Autor:  @Mendes-Rani   cd /d/repositores/SuperCalculadoraJava   cd /d/repositores/SuperCalculadoraJava
// Descrição: Este programa é uma calculadora que realiza várias operações matemáticas em um número inteiro fornecido pelo usuário,
// como resto da divisão, potência, raízes e valor absoluto.

package main;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner teclado = new Scanner(System.in);

        // Solicita ao usuário que digite um número
        System.out.print("Digite um número: ");
        int i = teclado.nextInt();

        // Calcula o resto da divisão do número por 2
        int resto = i % 2;

        // Calcula o número elevado ao cubo
        float elevCub = (float) Math.pow(i, 3);

        // Calcula a raiz quadrada do número
        float raizQuad = (float) Math.sqrt(i);

        // Calcula a raiz cúbica do número
        float raizCub = (float) Math.cbrt(i);

        // Calcula o valor absoluto do número
        int vlrAbs = Math.abs(i);

        // Exibe os resultados das operações realizadas
        System.out.printf("O número [%d] digitado, tem os respectivos valores em cada operação:\n", i);
        System.out.printf("O resto da divisão de %s por 2 é: %s \n", i, resto);
        System.out.printf("%s elevado ao cubo é: %.2f \n", i, elevCub);
        System.out.printf("A raiz quadrada de %s é: %.2f \n", i, raizQuad);
        System.out.printf("A raiz cubica de %s é: %.2f \n", i, raizCub);
        System.out.printf("O valor absoluto de %s é: %s \n", i, vlrAbs);
    }
}
