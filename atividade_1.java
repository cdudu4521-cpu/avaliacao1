import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    
        Scanner scanner = new Scanner(System.in);
        
        System.out.printf("Informe as 8 notas do aluno. Ao digitar cada nota, pressione a tecla ENTER.%n");
        float nota1 = scanner.nextFloat();
        float nota2 = scanner.nextFloat();
        float nota3 = scanner.nextFloat();
        float nota4 = scanner.nextFloat();
        float nota5 = scanner.nextFloat();
        float nota6 = scanner.nextFloat();
        float nota7 = scanner.nextFloat();
        float nota8 = scanner.nextFloat();
        
        float mediaBim_1 = (nota1 + nota2)/2;
        float mediaBim_2 = (nota3 + nota4)/2;
        float mediaSemest_1 = (mediaBim_1 + mediaBim_2)/2;

        System.out.printf("%n 1º Bimestre: %.1f", mediaBim_1);
        System.out.printf("%n 2º Bimestre: %.1f", mediaBim_2);
        System.out.printf("%n 1º Semestre: %.1f%n", mediaSemest_1);
        
        System.out.println("----------------------------------");
        
        float mediaBim_3 = (nota5 + nota6)/2;
        float mediaBim_4 = (nota7 + nota8)/2;
        float mediaSemest_2 = (mediaBim_3 + mediaBim_4)/2;
        
        System.out.printf("%n 3º Bimestre: %.1f", mediaBim_3);
        System.out.printf("%n 4º Bimestre: %.1f", mediaBim_4);
        System.out.printf("%n 2º Semestre: %.1f%n", mediaSemest_2);
        
        System.out.println("----------------------------------");
        
        float mediaFinal = (mediaSemest_1 + mediaSemest_2)/2;
        System.out.printf("%n Média Final: %.1f", mediaFinal);

        scanner.close();

	}
}
