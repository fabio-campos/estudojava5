import java.util.Scanner;

public class Main {
    public static void main(String[]ar){

        Scanner sc = new Scanner(System.in);

        double nota1, nota2, nota3;

        System.out.println("Digite abaixo as notas do seu aluno: ");

        nota1 = sc.nextDouble();
        nota2 = sc.nextDouble();
        nota3 = sc.nextDouble();

        double media = calcularMedia(nota1, nota2, nota3);

        if (media >= 7) {
            System.out.printf("Sua média é %.2f.%n%nParabéns, você foi aprovado!", media);
        } else {
            System.out.printf("Sua média é de %.2f.%n%nVocê foi reprovado :( tente novamente no ano que vem.", media);
        }

        sc.close();

    }

    public static double calcularMedia (double grade1, double grade2, double grade3){

        return (grade1 + grade2 + grade3) / 3;
    }

}